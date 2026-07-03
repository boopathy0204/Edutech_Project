package edutech.project.controller;

import edutech.project.dto.request.GradeRequestDTO;
import edutech.project.dto.response.GradeResponseDTO;
import edutech.project.repository.GradeRepo;
import edutech.project.service.GradeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grade")
public class GradeController {
    @Autowired
    private GradeService gradeService;

    @PostMapping
    public ResponseEntity<GradeResponseDTO> createGrade(@Valid @RequestBody GradeRequestDTO request) {
        GradeResponseDTO response = gradeService.createGrade(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @GetMapping("/{gradeId}")
    public ResponseEntity<GradeResponseDTO> getGradeById(@PathVariable Long gradeId) {
        return ResponseEntity.ok(gradeService.getGradeById(gradeId));
    }
    @GetMapping
    public ResponseEntity<List<GradeResponseDTO>> getAllGrades() {
        return ResponseEntity.ok(gradeService.getAllGrades());
    }
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<GradeResponseDTO>> getGradesByStudent(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(gradeService.getGradeByStudent(studentId));
    }
    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<List<GradeResponseDTO>> getGradesByAssignment(@PathVariable Long assignmentId) {
        return ResponseEntity.ok(gradeService.getGradeByAssignment(assignmentId));
    }
    @DeleteMapping("/{gradeId}")
    public ResponseEntity<String> deleteGrade(@PathVariable Long gradeId) {gradeService.deleteGrade(gradeId);
        return ResponseEntity.ok("Grade deleted successfully");
    }
}
