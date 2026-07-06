package edutech.project.repository;

import edutech.project.model.Course;
import edutech.project.model.DayOfWeek;
import edutech.project.model.Professor;
import edutech.project.model.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ScheduleRepo extends JpaRepository<Schedule,Long> {
    List<Schedule> findByCourse(Course course);
    List<Schedule> findByDayAndRoomNumber(DayOfWeek day, String roomNumber);
    List<Schedule> findByDayAndCourse_Professor(DayOfWeek day, Professor professor);
}
