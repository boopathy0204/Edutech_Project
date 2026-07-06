package edutech.project.controller;

import edutech.project.dto.response.AcademicRecordResponseDTO;
import edutech.project.service.AcademicRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/academic-records")
public class AcademicRecordController {
    @Autowired
    private AcademicRecordService academicRecordService;
    @GetMapping("/student/{studentId}")
    public ResponseEntity<AcademicRecordResponseDTO> getAcademicRecord(@PathVariable Long studentId) {
        return ResponseEntity.ok(academicRecordService.getAcademicRecord(studentId));
    }
}
