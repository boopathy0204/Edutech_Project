package edutech.project.serviceImpl;

import edutech.project.dto.response.AcademicRecordResponseDTO;
import edutech.project.dto.response.CourseRecordDTO;
import edutech.project.dto.response.FinalGradeDTO;
import edutech.project.exception.ResourceNotFoundException;
import edutech.project.model.Course;
import edutech.project.model.Enrollment;
import edutech.project.model.Student;
import edutech.project.repository.EnrollmentRepo;
import edutech.project.repository.StudentRepo;
import edutech.project.service.AcademicRecordService;
import edutech.project.service.GradeCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AcademicRecordServiceImpl implements AcademicRecordService {
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private EnrollmentRepo enrollmentRepo;
    @Autowired
    private GradeCalculationService gradeCalculationService;
    @Override
    public AcademicRecordResponseDTO getAcademicRecord(Long studentId) {
        Student student = studentRepo.findById(studentId).orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        List<Enrollment> enrollments = enrollmentRepo.findByStudent(student);
        List<CourseRecordDTO> courseRecords = new ArrayList<>();
        double totalPercentage = 0;
        int gradedCourses = 0;
        for (Enrollment enrollment : enrollments) {
            Course course = enrollment.getCourse();
            try {
                FinalGradeDTO finalGrade=gradeCalculationService.calculateFinalGrade(student.getStudentId(),course.getCourseId());
                CourseRecordDTO record=CourseRecordDTO.builder()
                                .courseId(course.getCourseId())
                                .courseName(course.getCourseName())
                                .professorName(course.getProfessor().getName())
                                .enrollmentStatus(String.valueOf(enrollment.getStatus()))
                                .averageMarks(finalGrade.getAverageMarks())
                                .averagePercentage(finalGrade.getAveragePercentage())
                                .finalGrade(finalGrade.getFinalLetterGrade())
                                .build();
                courseRecords.add(record);
                totalPercentage += finalGrade.getAveragePercentage();
                gradedCourses++;
            } catch (ResourceNotFoundException ex) {
                CourseRecordDTO record=CourseRecordDTO.builder()
                                .courseId(course.getCourseId())
                                .courseName(course.getCourseName())
                                .professorName(course.getProfessor().getName())
                                .enrollmentStatus(String.valueOf(enrollment.getStatus()))
                                .averageMarks(null)
                                .averagePercentage(null)
                                .finalGrade("Not Graded")
                                .build();
                courseRecords.add(record);
            }
        }
        double cgpa = 0;
        if (gradedCourses > 0) {
            cgpa = (totalPercentage / gradedCourses) / 10;
        }
        return AcademicRecordResponseDTO.builder()
                .studentId(student.getStudentId())
                .studentName(student.getFirstName())
                .totalCourses(enrollments.size())
                .cgpa(cgpa)
                .courses(courseRecords)
                .build();
    }
}
