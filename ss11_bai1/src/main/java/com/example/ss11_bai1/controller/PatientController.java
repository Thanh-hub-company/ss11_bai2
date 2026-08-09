package com.example.ss11_bai1.controller;

import com.example.ss11_bai1.dto.PatientRequest;
import com.example.ss11_bai1.entity.Patient; // <-- Import này sẽ sửa lỗi "cannot find symbol class Patient"
import com.example.ss11_bai1.service.PatientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
@Slf4j
public class PatientController {

    private final PatientService patientService;

    // API Bài 1: Thêm bệnh nhân (POST)
    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody PatientRequest request) {
        log.info("Tiếp nhận bệnh nhân mới: {}", request.getName());

        if (request.getAge() > 120) {
            log.warn("Cảnh báo: Bệnh nhân '{}' có số tuổi bất thường: {} tuổi!",
                    request.getName(), request.getAge());
        }

        return ResponseEntity.ok("Tiếp nhận thông tin bệnh nhân thành công!");
    }

    // API Bài 2: Tìm kiếm bệnh nhân (GET: /api/patients/search?name=...)
    @GetMapping("/search")
    public ResponseEntity<List<Patient>> searchPatients(@RequestParam(defaultValue = "") String name) {
        log.info("[INFO - Controller] Nhận yêu cầu tìm kiếm bệnh nhân với tên: '{}'", name);

        List<Patient> patients = patientService.searchPatients(name);

        return ResponseEntity.ok(patients);
    }
}