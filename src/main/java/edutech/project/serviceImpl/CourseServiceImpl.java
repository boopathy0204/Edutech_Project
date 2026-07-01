package edutech.project.serviceImpl;

import edutech.project.exception.*;
import edutech.project.repository.CourseRepo;
import edutech.project.repository.ProfessorRepo;
import edutech.project.service.CourseService;
import edutech.project.dto.request.CourseRequestDTO;
import edutech.project.dto.response.CourseResponseDTO;
import edutech.project.model.Course;
import edutech.project.model.Professor;
import lombok.Builder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service

public class CourseServiceImpl implements CourseService {
    @Autowired
    private  CourseRepo courseRepo;
    @Autowired
    private  ProfessorRepo professorRepo;

    @Override
    public CourseResponseDTO createCourse(CourseRequestDTO request) {
        // Check Professor Exists
        Professor professor = professorRepo.findById(request.getProfessorId())
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found"));

        // Check Duplicate Course Code
        if (courseRepo.existsByCourseCode(request.getCourseCode())) {
            throw new DuplicateResourceException("Course Code already exists");
        }

        Course course=new Course();
        // Create Entity
        course.setCourseCode(request.getCourseCode());
        course.setCourseName(request.getCourseName());
        course.setDescription(request.getDescription());
        course.setCredits(request.getCredits());
        course.setProfessor(professor);

        // Save
        Course savedCourse = courseRepo.save(course);

        // Return DTO
        return mapToResponse(savedCourse);
    }

    @Override
    public CourseResponseDTO getCourseById(Long courseId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        return mapToResponse(course);
    }

    @Override
    public List<CourseResponseDTO> getAllCourses() {
        List<Course> courses = courseRepo.findAll();
        List<CourseResponseDTO> courseResponseList = new ArrayList<>();
        for (Course course : courses) {
            courseResponseList.add(mapToResponse(course));
        }
        return courseResponseList;
    }

    @Override
    public void deleteCourse(Long courseId) {
        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));
        courseRepo.delete(course);
    }

    @Override
    public CourseResponseDTO updateCourse(Long courseId, CourseRequestDTO request) {

        Course course = courseRepo.findById(courseId)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found"));

        Professor professor = professorRepo.findById(request.getProfessorId())
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found"));

        if (courseRepo.existsByCourseCodeAndCourseIdNot(request.getCourseCode(), courseId)) {
            throw new DuplicateResourceException("Course Code already exists");
        }
        course.setCourseCode(request.getCourseCode());
        course.setCourseName(request.getCourseName());
        course.setDescription(request.getDescription());
        course.setCredits(request.getCredits());
        course.setProfessor(professor);
        Course updatedCourse = courseRepo.save(course);
        return mapToResponse(updatedCourse);
    }

    @Override
    public List<CourseResponseDTO> getCoursesByProfessor(Long professorId) {
        Professor professor = professorRepo.findById(professorId)
                .orElseThrow(() -> new ResourceNotFoundException("Professor not found"));
        List<Course> courses = courseRepo.findByProfessor(professor);
        List<CourseResponseDTO> responseList = new ArrayList<>();

        for (Course course : courses) {
            responseList.add(mapToResponse(course));
        }
        return responseList;
    }
    private CourseResponseDTO mapToResponse(Course course) {
        return CourseResponseDTO.builder()
                .courseId(course.getCourseId())
                .courseCode(course.getCourseCode())
                .courseName(course.getCourseName())
                .description(course.getDescription())
                .credits(course.getCredits())
                .professorId(course.getProfessor().getProfessorId())
                .professorName(course.getProfessor().getName())
                .build();
    }
}
