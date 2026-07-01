package edutech.project.controller;

import edutech.project.dto.request.EnrollmentRequestDTO;
import edutech.project.dto.response.CourseStudentDTO;
import edutech.project.dto.response.EnrollmentResponseDTO;
import edutech.project.dto.response.StudentCourseDTO;
import edutech.project.model.Enrollment;
import edutech.project.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollment")
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;
     @PostMapping
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(@Valid @RequestBody EnrollmentRequestDTO request){
         EnrollmentResponseDTO response=enrollmentService.createEnrollment(request);
         return new ResponseEntity<>(response,HttpStatus.CREATED);
     }

     @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments(){
         return ResponseEntity.ok(enrollmentService.getAllEnrollment());
     }
     @GetMapping("/{enrollmentId}")
    public ResponseEntity<EnrollmentResponseDTO> getEnrollmentById(@PathVariable Long enrollmentId){
         return ResponseEntity.ok(enrollmentService.getEnrollmentById(enrollmentId));
     }
     @PatchMapping("/{enrollmentId}/status")
    public ResponseEntity<EnrollmentResponseDTO> updateEnrollmentStatus(@PathVariable Long enrollmentId,@RequestBody String status){
         return ResponseEntity.ok(enrollmentService.updateEnrollmentStatus(enrollmentId,status));
     }
     @DeleteMapping("/{enrollmentId}")
    public ResponseEntity<String> deleteEnrollment(@PathVariable Long enrollmentId){
         enrollmentService.deleteEnrollment(enrollmentId);
         return ResponseEntity.ok("Deleted successfully");
     }
     @GetMapping("/student/{studentId}")
     public ResponseEntity<List<StudentCourseDTO>> getCoursesByStudent(@PathVariable Long studentId) {
         return ResponseEntity.ok(enrollmentService.getCoursesByStudent(studentId));
     }
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<CourseStudentDTO>> getStudentsByCourse(@PathVariable Long courseId) {

        return ResponseEntity.ok(enrollmentService.getStudentsByCourse(courseId));

    }

}
