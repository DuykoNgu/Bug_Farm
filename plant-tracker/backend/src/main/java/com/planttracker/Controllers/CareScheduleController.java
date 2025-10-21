// package com.planttracker.Controllers;

// import java.util.List;

// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.DeleteMapping;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.PutMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.planttracker.Models.CareSchedule;
// import com.planttracker.Services.CareScheduleService;

// @RestController
// @RequestMapping("/api/care-schedules")
// public class CareScheduleController {

// private final CareScheduleService service;

// public CareScheduleController(CareScheduleService service) {
// this.service = service;
// }

// @GetMapping
// public ResponseEntity<List<CareSchedule>> list() {
// return ResponseEntity.ok(service.listByUser());
// }

// @GetMapping("/plant/{plantId}")
// public ResponseEntity<List<CareSchedule>> listByPlant(@PathVariable Long
// plantId) {
// return ResponseEntity.ok(service.listByPlant(plantId));
// }

// @GetMapping("/{id}")
// public ResponseEntity<CareSchedule> get(@PathVariable Long id) {
// return ResponseEntity.ok(service.get(id));
// }

// @PostMapping
// public ResponseEntity<CareSchedule> create(@RequestBody CareSchedule cs) {
// CareSchedule created = service.create(cs);
// return ResponseEntity.ok(created);
// }

// @PutMapping("/{id}")
// public ResponseEntity<CareSchedule> update(@PathVariable Long id,
// @RequestBody CareSchedule cs) {
// return ResponseEntity.ok(service.update(id, cs));
// }

// @DeleteMapping("/{id}")
// public ResponseEntity<Void> delete(@PathVariable Long id) {
// service.delete(id);
// return ResponseEntity.noContent().build();
// }
// }
