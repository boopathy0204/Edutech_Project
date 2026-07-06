package edutech.project.controller;

import edutech.project.dto.report.AcademicProgressDTO;
import edutech.project.dto.report.CourseParticipationDTO;
import edutech.project.dto.report.StudentPerformanceDTO;
import edutech.project.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/report")
public class ReportController {
    @Autowired
    private ReportService reportService;

    @GetMapping("/student-performance")
    public ResponseEntity<StudentPerformanceDTO> getStudentPerformanceReport() {
        return ResponseEntity.ok(reportService.getStudentPerformanceReport());
    }
    @GetMapping("/course-participation")
    public ResponseEntity<List<CourseParticipationDTO>> getCourseParticipationReport() {
        return ResponseEntity.ok(reportService.getCourseParticipationReport());
    }
    @GetMapping("/academic-progress")
    public ResponseEntity<List<AcademicProgressDTO>> getAcademicProgressReport() {
        return ResponseEntity.ok(reportService.getAcademicProgressReport());
    }
}
