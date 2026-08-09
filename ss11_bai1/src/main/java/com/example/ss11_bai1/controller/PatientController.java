package com.example.ss11_bai1.controller;

import com.example.ss11_bai1.dto.PatientRequest;
import com.example.ss11_bai1.entity.Patient;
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

    @PostMapping
    public ResponseEntity<String> addPatient(@RequestBody PatientRequest request) {
        // Ghi nhận Audit Log lịch sử khám bệnh/tiếp nhận bệnh nhân
        log.info("[AUDIT] Tiếp nhận hồ sơ bệnh nhân: {} | Tuổi: {}", request.getName(), request.getAge());

        if (request.getAge() > 120) {
            log.warn("[AUDIT WARNING] Cảnh báo tuổi bất thường đối với bệnh nhân: {}", request.getName());
        }

        return ResponseEntity.ok("Đã lưu hồ sơ bệnh nhân vào hệ thống!");
    }

    @GetMapping("/search")
    public ResponseEntity<List<Patient>> searchPatients(@RequestParam(defaultValue = "") String name) {
        log.info("[INFO - Controller] Nhận yêu cầu tìm kiếm bệnh nhân với tên: '{}'", name);

        List<Patient> patients = patientService.searchPatients(name);

        return ResponseEntity.ok(patients);
    }

    // THÊM MỚI: API thử nghiệm gây lỗi hệ thống (chia cho 0) để kiểm tra GlobalExceptionHandler
    @GetMapping("/test-error")
    public ResponseEntity<String> testError() {
        log.info("Thực hiện phép tính thử nghiệm gây ra lỗi hệ thống...");
        int result = 10 / 0; // Cố tình tạo ngoại lệ ArithmeticException (/ by zero)
        return ResponseEntity.ok("Kết quả: " + result);
    }
}