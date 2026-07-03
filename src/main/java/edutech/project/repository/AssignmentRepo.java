package edutech.project.repository;

import edutech.project.model.Assignment;
import edutech.project.model.Course;
import edutech.project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepo extends JpaRepository<Assignment,Long> {
    List<Assignment> findByCourse(Course course);
    boolean existsByCourseAndTitle(Course course, String title);
    boolean existsByCourseAndTitleAndAssignmentIdNot(Course course ,String title,Long assingmentId);
}
