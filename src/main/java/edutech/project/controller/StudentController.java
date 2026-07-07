package edutech.project.controller;

import edutech.project.dto.request.StudentRequestDTO;
import edutech.project.dto.response.BulkImportSummaryDTO;
import edutech.project.dto.response.StudentResponseDTO;
import edutech.project.service.StudentService;
import edutech.project.util.ExcelHelper;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO request) {
        StudentResponseDTO response = studentService.createStudent(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<StudentResponseDTO>> getAllStudent() {
        List<StudentResponseDTO> response = studentService.getAllStudent();
        return ResponseEntity.ok(response);
    }
    @PreAuthorize("hasAnyRole('ADMIN','PROFESSOR','STUDENT')")
    @GetMapping("/{studentId}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long studentId) {
        return ResponseEntity.ok(studentService.getStudentById(studentId));
    }
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{studentId}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long studentId) {
        studentService.deleteStudent(studentId);
        return ResponseEntity.ok("deleted successfully");
    }
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{studentId}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long studentId, @Valid @RequestBody StudentRequestDTO request) {
        return ResponseEntity.ok(studentService.updateStudent(studentId, request));
    }

    // Bulk-create hundreds/thousands of student logins + profiles from one Excel sheet.
    // Header row (row 1 in Excel) + columns: registrationNumber, firstName, lastName, phone,
    // department, program, email, username(optional)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping(value = "/bulk-import", consumes = "multipart/form-data")
    public ResponseEntity<BulkImportSummaryDTO> bulkImportStudents(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(BulkImportSummaryDTO.builder()
                    .totalRows(0)
                    .successCount(0)
                    .failureCount(0).build());
        }
        if (!ExcelHelper.isExcelFile(file)) {
            return ResponseEntity.badRequest().body(BulkImportSummaryDTO.builder()
                    .totalRows(0)
                    .successCount(0)
                    .failureCount(0).build());
        }
        return ResponseEntity.ok(studentService.bulkImportStudents(file));
    }
}