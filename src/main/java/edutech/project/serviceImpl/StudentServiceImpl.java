package edutech.project.serviceImpl;

import edutech.project.dto.request.StudentRequestDTO;
import edutech.project.dto.response.BulkImportRowResultDTO;
import edutech.project.dto.response.BulkImportSummaryDTO;
import edutech.project.dto.response.StudentResponseDTO;
import edutech.project.exception.DuplicateResourceException;
import edutech.project.exception.ResourceNotFoundException;
import edutech.project.model.Student;
import edutech.project.model.User;
import edutech.project.repository.StudentRepo;
import edutech.project.repository.UserRepo;
import edutech.project.service.StudentService;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private UserRepo userRepo;
    @Autowired
    private StudentRowImporter studentRowImporter;

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO request){
        User user = userRepo.findById(request.getUserId()).orElseThrow(()-> new ResourceNotFoundException("User not found"));
        if(studentRepo.existsByUser(user)){
            throw new DuplicateResourceException("This user is already assigned to another student");
        }
        if(studentRepo.existsByRegistrationNumber(request.getRegistrationNumber())){
            throw new DuplicateResourceException("RegistrationNumber already exist");
        }
        Student student=new Student();
        student.setRegistrationNumber(request.getRegistrationNumber());
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setPhone(request.getPhone());
        student.setProgram(request.getProgram());
        student.setDepartment(request.getDepartment());
        student.setUser(user);
        //save
        Student saved=studentRepo.save(student);
        return maptoResponse(saved);
    }

    @Override
    public StudentResponseDTO getStudentById(Long studentId){
         Student student =studentRepo.findById(studentId).orElseThrow(()-> new ResourceNotFoundException("student not found"));
         return maptoResponse(student);
    }
    @Override
    public List<StudentResponseDTO> getAllStudent (){
        List<Student> students=studentRepo.findAll();
        List<StudentResponseDTO> response=new ArrayList<>();
        for(Student std:students){
            response.add(maptoResponse(std));
        }
        return response;
    }

    @Override
    public void deleteStudent(Long studentId){
        Student student =studentRepo.findById(studentId).orElseThrow(()-> new ResourceNotFoundException("student not found"));
        studentRepo.delete(student);
    }
    @Override
    public StudentResponseDTO updateStudent(Long studentId,StudentRequestDTO request){
        Student student =studentRepo.findById(studentId).orElseThrow(()-> new ResourceNotFoundException("student not found"));
        if(studentRepo.existsByRegistrationNumberAndStudentIdNot(request.getRegistrationNumber(), studentId)){
            throw new DuplicateResourceException("RegistrationNumber already exists");
        }
        User user = userRepo.findById(request.getUserId()).orElseThrow(()-> new ResourceNotFoundException("User not found"));
        if(studentRepo.existsByUserAndStudentIdNot(user,studentId)){
            throw new DuplicateResourceException("This user is already assigned to another student");
        }
        student.setRegistrationNumber(request.getRegistrationNumber());
        student.setFirstName(request.getFirstName());
        student.setLastName(request.getLastName());
        student.setPhone(request.getPhone());
        student.setDepartment(request.getDepartment());
        student.setUser(user);
        //save
        Student saved=studentRepo.save(student);
        return maptoResponse(saved);
    }


    @Override
    public BulkImportSummaryDTO bulkImportStudents(MultipartFile file) {
        List<BulkImportRowResultDTO> results = new ArrayList<>();
        int success = 0, failure = 0;

        try (InputStream is = file.getInputStream(); Workbook workbook = WorkbookFactory.create(is)) {
            Sheet sheet = workbook.getSheetAt(0);
            int lastRow = sheet.getLastRowNum();

            for (int i = 1; i <= lastRow; i++) { // row 0 = header, skipped
                Row row = sheet.getRow(i);
                if (row == null) continue;

                try {
                    BulkImportRowResultDTO result = studentRowImporter.importRow(row, i + 1);
                    results.add(result);
                    success++;
                } catch (Exception ex) {
                    results.add(BulkImportRowResultDTO.builder()
                            .rowNumber(i + 1)
                            .success(false)
                            .message(ex.getMessage())
                            .build());
                    failure++;
                }
            }
        } catch (Exception e) {
            throw new IllegalArgumentException("Could not read the Excel file: " + e.getMessage());
        }

        return BulkImportSummaryDTO.builder()
                .totalRows(results.size())
                .successCount(success)
                .failureCount(failure)
                .results(results)
                .build();
    }
    private StudentResponseDTO maptoResponse(Student student){
        return StudentResponseDTO.builder()
                .studentId(student.getStudentId())
                .registrationNumber(student.getRegistrationNumber())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .phone(student.getPhone())
                .department(student.getDepartment())
                .program(student.getProgram())
                .created_at(student.getCreated_at())
                .userId(student.getUser().getUserId())
                .username(student.getUser().getUsername()).build();
    }
}
