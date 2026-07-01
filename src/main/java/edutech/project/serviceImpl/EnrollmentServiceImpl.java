package edutech.project.serviceImpl;

import edutech.project.dto.request.EnrollmentRequestDTO;
import edutech.project.dto.response.CourseStudentDTO;
import edutech.project.dto.response.EnrollmentResponseDTO;
import edutech.project.dto.response.StudentCourseDTO;
import edutech.project.exception.DuplicateResourceException;
import edutech.project.exception.ResourceNotFoundException;
import edutech.project.model.Course;
import edutech.project.model.Enrollment;
import edutech.project.model.EnrollmentStatus;
import edutech.project.model.Student;
import edutech.project.repository.CourseRepo;
import edutech.project.repository.EnrollmentRepo;
import edutech.project.repository.StudentRepo;
import edutech.project.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    @Autowired
    private EnrollmentRepo enrollmentRepo;
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private CourseRepo courseRepo;
    public EnrollmentResponseDTO createEnrollment(EnrollmentRequestDTO request){
        Student student= studentRepo.findById(request.getStudentId()).orElseThrow(()-> new ResourceNotFoundException("student not found"));
        Course course=courseRepo.findById(request.getCourseId()).orElseThrow(()->new ResourceNotFoundException("course not found"));
        if(enrollmentRepo.existsByStudentAndCourse(student,course)){
            throw new DuplicateResourceException("Student already enrolled in this course");
        }
        Enrollment enrollment=new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setStatus(EnrollmentStatus.ACTIVE);
        Enrollment saved = enrollmentRepo.save(enrollment);
        return maptoResponse(saved);
    }
    @Override
    public EnrollmentResponseDTO getEnrollmentById(Long enrollmentId){
        Enrollment enrollment = enrollmentRepo.findById(enrollmentId).orElseThrow(()-> new ResourceNotFoundException("Resource not found"));
        return maptoResponse(enrollment);
    }
     @Override
     public List<EnrollmentResponseDTO> getAllEnrollment(){
        List<Enrollment> enrollments = enrollmentRepo.findAll();
        List<EnrollmentResponseDTO> response = new ArrayList<>();
        for(Enrollment enrollment : enrollments){
            response.add(maptoResponse(enrollment));
        }
        return response;
     }
     @Override
     public void deleteEnrollment(Long enrollmentId){
         Enrollment enrollment = enrollmentRepo.findById(enrollmentId).orElseThrow(()-> new ResourceNotFoundException("Resource not found"));
         enrollmentRepo.delete(enrollment);
     }
     @Override
     public EnrollmentResponseDTO updateEnrollmentStatus(Long enrollmentId,String status){
         Enrollment enrollment = enrollmentRepo.findById(enrollmentId).orElseThrow(()-> new ResourceNotFoundException("Resource not found"));
         if(status.equalsIgnoreCase("Active")) {
             enrollment.setStatus(EnrollmentStatus.ACTIVE);
         }
         else if (status.equalsIgnoreCase("Dropped")) {
             enrollment.setStatus(EnrollmentStatus.DROPPED);
         }
         else if(status.equalsIgnoreCase("Completed")){
             enrollment.setStatus(EnrollmentStatus.COMPLETED);
         }
         else{
             throw new IllegalArgumentException("Invalid Status");
         }
         Enrollment saved=enrollmentRepo.save(enrollment);
         return maptoResponse(saved);
     }
    @Override
    public List<StudentCourseDTO> getCoursesByStudent(Long studentId){
        Student student = studentRepo.findById(studentId).orElseThrow(()-> new ResourceNotFoundException("Student not found"));
        List<Enrollment> enrollments=enrollmentRepo.findByStudent(student);
        List<StudentCourseDTO> courses=new ArrayList<>();
        for(Enrollment enrollment:enrollments){
            courses.add(maptoStudentCourse(enrollment));
        }
        return courses;

    }
    @Override
    public List<CourseStudentDTO> getStudentsByCourse(Long courseId){
        Course course = courseRepo.findById(courseId).orElseThrow(()-> new ResourceNotFoundException("Student not found"));
        List<Enrollment> enrollments=enrollmentRepo.findByCourse(course);
        List<CourseStudentDTO> student=new ArrayList<>();
        for(Enrollment enrollment:enrollments){
            student.add(maptoCourseStudent(enrollment));
        }
        return student;

    }
    private CourseStudentDTO maptoCourseStudent(Enrollment enrollment){
        return CourseStudentDTO.builder()
                .studentId(enrollment.getStudent().getStudentId())
                .studentName(enrollment.getStudent().getFirstName())
                .status(String.valueOf(enrollment.getStatus()))
                .enrollmentDate(enrollment.getEnrollmentDate()).build();
    }
    private StudentCourseDTO maptoStudentCourse(Enrollment enrollment){
        return StudentCourseDTO.builder()
                .courseId(enrollment.getCourse().getCourseId())
                .courseName(enrollment.getCourse().getCourseName())
                .status(String.valueOf(enrollment.getStatus()))
                .enrollmentDate(enrollment.getEnrollmentDate()).build();
    }
    private EnrollmentResponseDTO maptoResponse(Enrollment enrollment){
        return EnrollmentResponseDTO.builder()
                .enrollmentId(enrollment.getEnrollmentId())
                .studentId(enrollment.getStudent().getStudentId())
                .studentName(enrollment.getStudent().getFirstName())
                .courseId(enrollment.getCourse().getCourseId())
                .courseName(enrollment.getCourse().getCourseName())
                .enrollmentDate((enrollment.getEnrollmentDate()))
                .status(String.valueOf(enrollment.getStatus())).build();
    }

}
