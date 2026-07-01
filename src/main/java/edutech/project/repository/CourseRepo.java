package edutech.project.repository;

import edutech.project.model.Course;
import edutech.project.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepo extends JpaRepository<Course,Long> {
    List<Course> findByProfessor(Professor professor);
    boolean existsByCourseCode(String courseCode);
    boolean existsByCourseCodeAndCourseIdNot(String courseCode, Long courseId);
}
