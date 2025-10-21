package com.planttracker.Services;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.planttracker.Models.Plants;
import com.planttracker.Models.CareSchedules;
import com.planttracker.Models.PlantReport;
import com.planttracker.Models.PlantStatus;
import com.planttracker.Repositories.CareScheduleRepository;
import com.planttracker.Repositories.PlantRepository;
import com.planttracker.Repositories.PlantReportRepository;
import com.planttracker.Repositories.PlantStatusRepository;

@Service
public class CareScheduleService {

     private final CareScheduleRepository scheduleRepo;
     private final PlantRepository plantRepo;
     private final PlantReportRepository reportRepo;
     private final PlantStatusRepository statusRepo;
     private final ChatGPTAIService chatGPTAIService;

     public CareScheduleService(CareScheduleRepository scheduleRepo,
               PlantRepository plantRepo,
               PlantReportRepository reportRepo,
               PlantStatusRepository statusRepo,
               ChatGPTAIService chatGPTAIService) {
          this.scheduleRepo = scheduleRepo;
          this.plantRepo = plantRepo;
          this.reportRepo = reportRepo;
          this.statusRepo = statusRepo;
          this.chatGPTAIService = chatGPTAIService;
     }

     public List<CareSchedules> getSchedules(Long plantId) {
          return scheduleRepo.findByPlant_Id(plantId);
     }

     @Transactional
     public CareSchedules createSchedule(Long plantId, String activity, LocalDateTime scheduledAt) {
          Plants plant = plantRepo.findById(plantId).orElseThrow(() -> new RuntimeException("Plant not found"));

          CareSchedules schedule = new CareSchedules();
          schedule.setPlants(plant);
          schedule.setActivity(activity);
          schedule.setScheduledAt(scheduledAt);
          return scheduleRepo.save(schedule);
     }

     @Transactional
     public void generateSchedulesAI(Long plantId) throws IOException {
          Plants plant = plantRepo.findById(plantId).orElseThrow(() -> new RuntimeException("Plant not found"));

          // Lấy report & status mới nhất
          PlantReport latestReport = reportRepo.findByPlant_IdOrderByDateAsc(plantId).stream()
                    .reduce((first, second) -> second).orElse(null);
          PlantStatus latestStatus = statusRepo.findByPlants_IdOrderByUpdateAtAsc(plantId).stream().findFirst()
                    .orElse(null);

          String prompt = String.format(
                    "Cây '%s' hiện trạng '%s'. Nhiệt độ: %s°C, độ ẩm: %s%%, chiều cao: %s cm. "
                              + "Hãy gợi ý lịch chăm sóc tuần tới, liệt kê hành động với thời gian thực tế (tưới nước, bón phân, phòng bệnh).",
                    plant.getName(),
                    latestStatus != null ? latestStatus.getStatus() : "Không rõ",
                    latestReport != null ? latestReport.getTemperature() : "Không rõ",
                    latestReport != null ? latestReport.getHumidity() : "Không rõ",
                    latestReport != null ? latestReport.getHeight() : "Không rõ");

          String advice = chatGPTAIService.getCareAdvice(prompt);

          // Tạm thời: lưu advice như 1 activity (có thể parse để chia ra nhiều
          // careSchedules)
          CareSchedules schedule = new CareSchedules();
          schedule.setPlants(plant);
          schedule.setActivity(advice);
          schedule.setScheduledAt(LocalDateTime.now().plusDays(1));
          scheduleRepo.save(schedule);
     }
}
