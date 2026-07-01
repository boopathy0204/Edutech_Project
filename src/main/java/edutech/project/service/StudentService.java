package edutech.project.service;

import edutech.project.dto.request.StudentRequestDTO;
import edutech.project.dto.response.StudentResponseDTO;

import java.util.List;


public interface StudentService {
    StudentResponseDTO createStudent(StudentRequestDTO request);
    StudentResponseDTO getStudentById(Long studentId);
    List<StudentResponseDTO> getAllStudent();
    void deleteStudent(Long studentId);
    StudentResponseDTO updateStudent(Long studentId,StudentRequestDTO request);
}
