package edutech.project.controller;

import edutech.project.dto.request.AssignmentRequestDTO;
import edutech.project.dto.response.AssignmentByCourseResponseDTO;
import edutech.project.dto.response.AssignmentResponseDTO;
import edutech.project.service.AssignmentService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignment")
public class AssignmentController {
    @Autowired
    private AssignmentService assignmentService;
    @PostMapping
    public ResponseEntity<AssignmentResponseDTO> createAssignment(@Valid @RequestBody AssignmentRequestDTO request){
        AssignmentResponseDTO response=assignmentService.createAssignment(request);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<AssignmentResponseDTO>> getAllAssignment(){
        return ResponseEntity.ok(assignmentService.getAllAssignment());
    }
    @GetMapping("/{assignmentId}")
    public ResponseEntity<AssignmentResponseDTO> getAssignmentById(@PathVariable Long assignmentId){
        return ResponseEntity.ok(assignmentService.getAssignmentById(assignmentId));
    }
    @DeleteMapping("/{assignmentId}")
    public ResponseEntity<String> deleteAssignment(@PathVariable Long assignmentId){
        assignmentService.deleteAssignment(assignmentId);
        return  ResponseEntity.ok("Deleted successfully");
    }
    @PutMapping("/{assignmentId}")
    public ResponseEntity<AssignmentResponseDTO> updateAssignment(@PathVariable Long assignmentId,@Valid @RequestBody AssignmentRequestDTO request){
        AssignmentResponseDTO response=assignmentService.updateAssignment(assignmentId,request);
        return ResponseEntity.ok(response);
    }
    @GetMapping("/course/{courseId}")
    public ResponseEntity<List<AssignmentByCourseResponseDTO>> getAssignmentByCourse(@PathVariable Long courseId){
        return ResponseEntity.ok(assignmentService.getAssignmentByCourse(courseId));
    }
}
