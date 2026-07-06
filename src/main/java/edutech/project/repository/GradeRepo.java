package edutech.project.repository;

import edutech.project.model.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GradeRepo extends JpaRepository<Grade,Long> {
    boolean existsBySubmission(Submission submission);
    List<Grade> findBySubmission_Student(Student student);
    List<Grade> findBySubmission_Assignment(Assignment assignment);
    List<Grade> findBySubmission_StudentAndSubmission_Assignment_Course(Student student, Course course);
}
