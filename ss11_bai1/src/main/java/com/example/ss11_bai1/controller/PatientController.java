package com.example.ss11_bai1.controller;


import com.example.ss11_bai1.dto.PatientRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/patients")
@Slf4j // Tự động tạo biến 'log' (org.slf4j.Logger)
public class PatientController {

    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody PatientRequest request) {
        // 1. Log INFO: Ghi nhận tên bệnh nhân vừa được gửi lên
        log.info("Tiếp nhận bệnh nhân mới: {}", request.getName());

        // 2. Log WARN: Ghi cảnh báo nếu tuổi bệnh nhân lớn hơn 120
        if (request.getAge() > 120) {
            log.warn("Cảnh báo: Bệnh nhân '{}' có số tuổi bất thường: {} tuổi!",
                    request.getName(), request.getAge());
        }

        return ResponseEntity.ok("Tiếp nhận thông tin bệnh nhân thành công!");
    }
}