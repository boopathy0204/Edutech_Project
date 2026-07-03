package edutech.project.repository;

import edutech.project.model.Student;
import edutech.project.model.Submission;
import edutech.project.model.Assignment;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubmissionRepo extends JpaRepository<Submission,Long> {
    boolean existsByStudentAndAssignment(Student student, Assignment assignment);
    List<Submission> findByStudent(Student student);
    List<Submission> findByAssignment(Assignment assignment);
}
