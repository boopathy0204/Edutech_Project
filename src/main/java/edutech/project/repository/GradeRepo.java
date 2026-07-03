package edutech.project.repository;

import edutech.project.model.Assignment;
import edutech.project.model.Grade;
import edutech.project.model.Student;
import edutech.project.model.Submission;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GradeRepo extends JpaRepository<Grade,Long> {
    boolean existsBySubmission(Submission submission);
    List<Grade> findBySubmission_Student(Student student);
    List<Grade> findBySubmission_Assignment(Assignment assignment);
}
