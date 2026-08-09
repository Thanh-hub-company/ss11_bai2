package com.example.ss11_bai1.service;

import com.example.ss11_bai1.entity.Patient;
import com.example.ss11_bai1.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class PatientService {

    private final PatientRepository patientRepository;

    // Định nghĩa đúng hàm searchPatients mà Controller đang gọi
    public List<Patient> searchPatients(String name) {
        log.trace("[TRACE - Service] Bắt đầu tìm kiếm bệnh nhân chứa từ khóa: '{}'", name);

        // Dòng này gửi truy vấn xuống DB -> Trigger Hibernate in SQL ra Console
        List<Patient> result = patientRepository.findByNameContainingIgnoreCase(name);

        log.debug("[DEBUG - Service] Tìm thấy {} bệnh nhân", result.size());
        return result;
    }
}