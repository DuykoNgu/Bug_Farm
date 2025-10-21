package com.planttracker.Controllers;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.planttracker.Models.Plants;
import com.planttracker.Services.PlantService;

@RestController
@RequestMapping("/api/plants")
public class PlantController {

    private final PlantService plantService;

    public PlantController(PlantService plantService) {
        this.plantService = plantService;
    }

    // 🔹 Lấy tất cả cây (user chỉ thấy cây của mình, admin thấy tất cả)
    @GetMapping
    public List<Plants> getAll() {
        return plantService.listPlants();
    }

    // 🔹 Lấy chi tiết 1 cây
    @GetMapping("/{id}")
    public ResponseEntity<Plants> getById(@PathVariable Long id) {
        Plants p = plantService.getPlant(id);
        return ResponseEntity.ok(p);
    }

    // 🔹 Thêm cây mới
    @PostMapping
    public ResponseEntity<Plants> addPlant(@RequestBody Plants p) {
        Plants created = plantService.createPlant(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 🔹 Cập nhật cây
    @PutMapping("/{id}")
    public ResponseEntity<Plants> updatePlant(@PathVariable Long id, @RequestBody Plants p) {
        Plants updated = plantService.updatePlant(id, p);
        return ResponseEntity.ok(updated);
    }

    // 🔹 Xóa cây
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlant(@PathVariable Long id) {
        plantService.deletePlant(id);
        return ResponseEntity.noContent().build();
    }
}
