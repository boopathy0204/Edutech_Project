package edutech.project.serviceImpl;

import edutech.project.dto.report.AcademicProgressDTO;
import edutech.project.dto.response.AcademicRecordResponseDTO;
import edutech.project.model.Course;
import edutech.project.model.Enrollment;
import edutech.project.model.Grade;
import edutech.project.dto.report.StudentPerformanceDTO;
import edutech.project.dto.report.CourseParticipationDTO;
import edutech.project.model.Student;
import edutech.project.repository.CourseRepo;
import edutech.project.repository.EnrollmentRepo;
import edutech.project.repository.GradeRepo;
import edutech.project.repository.StudentRepo;
import edutech.project.service.AcademicRecordService;
import edutech.project.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class ReportServiceImpl implements ReportService {
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private GradeRepo gradeRepo;
    @Autowired
    private EnrollmentRepo enrollmentRepo;
    @Autowired
    private AcademicRecordService academicRecordService;
    @Autowired
    private CourseRepo courseRepo;
    @Override
    public StudentPerformanceDTO getStudentPerformanceReport() {
        List<Student> students = studentRepo.findAll();
        List<Grade> grades = gradeRepo.findAll();
        double totalPercentage = 0;
        double highestPercentage = 0;
        double lowestPercentage = 100;
        for (Grade grade : grades) {
            totalPercentage += grade.getPercentage();
            if (grade.getPercentage() > highestPercentage) {
                highestPercentage = grade.getPercentage();
            }
            if (grade.getPercentage() < lowestPercentage) {
                lowestPercentage = grade.getPercentage();
            }
        }
        double averagePercentage = 0;
        if (!grades.isEmpty()) {
            averagePercentage = totalPercentage / grades.size();
        }
        return StudentPerformanceDTO.builder()
                .totalStudents((long) students.size())
                .studentsWithGrades(countStudentsWithGrades(grades))
                .averagePercentage(averagePercentage)
                .highestPercentage(highestPercentage)
                .lowestPercentage(lowestPercentage)
                .build();
    }
    private long countStudentsWithGrades(List<Grade> grades) {
        Set<Long> studentIds = new HashSet<>();
        for (Grade grade : grades) {
            studentIds.add(grade.getSubmission().getStudent().getStudentId());
        }
        return studentIds.size();
    }
    @Override
    public List<CourseParticipationDTO> getCourseParticipationReport() {
        List<Course> courses =courseRepo.findAll();
        List<CourseParticipationDTO> response=new ArrayList<>();
        for (Course course : courses) {
            List<Enrollment> enrollments=enrollmentRepo.findByCourse(course);
            CourseParticipationDTO dto=CourseParticipationDTO.builder()
                    .courseId(course.getCourseId())
                    .courseName(course.getCourseName())
                    .courseCode(course.getCourseCode())
                    .totalEnrollments(enrollments.size())
                    .build();
            response.add(dto);
        }
        return response;
    }
    @Override
    public List<AcademicProgressDTO> getAcademicProgressReport() {
        List<Student> students=studentRepo.findAll();
        List<AcademicProgressDTO> response=new ArrayList<>();
        for (Student student : students) {
            AcademicRecordResponseDTO academicRecord=academicRecordService.getAcademicRecord(student.getStudentId());
            AcademicProgressDTO dto = AcademicProgressDTO.builder()
                            .studentId(student.getStudentId())
                            .studentName(student.getFirstName())
                            .totalCourses(academicRecord.getTotalCourses())
                            .cgpa(academicRecord.getCgpa())
                            .build();
            response.add(dto);
        }
        return response;
    }
}
