package edutech.project.repository;

import edutech.project.model.Course;
import edutech.project.model.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CourseMaterialRepo extends JpaRepository<CourseMaterial,Long> {
    List<CourseMaterial> findByCourse(Course course);
}
