package edutech.project.serviceImpl;

import edutech.project.dto.response.BulkImportRowResultDTO;
import edutech.project.exception.DuplicateResourceException;
import edutech.project.model.Role;
import edutech.project.model.Student;
import edutech.project.model.User;
import edutech.project.repository.StudentRepo;
import edutech.project.repository.UserRepo;
import edutech.project.util.ExcelHelper;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/**
 * Separate bean (not a private method inside StudentServiceImpl) so that @Transactional
 * actually applies per row. Spring's proxy-based AOP can't intercept a method calling
 * itself from within the same class - a very common gotcha with bulk-import loops.
 *
 * Excel columns expected, in this exact order, with row 0 as a header (skipped by the caller):
 * A: registrationNumber | B: firstName | C: lastName | D: phone
 * E: department | F: program | G: email | H: username (optional - defaults to registrationNumber)
 */
@Component
public class StudentRowImporter {

    @Autowired private StudentRepo studentRepo;
    @Autowired private UserRepo userRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    @Transactional
    public BulkImportRowResultDTO importRow(Row row, int rowNumber) {
        String registrationNumber = ExcelHelper.readCell(row, 0);
        String firstName = ExcelHelper.readCell(row, 1);
        String lastName = ExcelHelper.readCell(row, 2);
        String phone = ExcelHelper.readCell(row, 3);
        String department = ExcelHelper.readCell(row, 4);
        String program = ExcelHelper.readCell(row, 5);
        String email = ExcelHelper.readCell(row, 6);
        String username = ExcelHelper.readCell(row, 7);

        if (registrationNumber == null || firstName == null || phone == null
                || department == null || program == null || email == null) {
            throw new IllegalArgumentException("Missing required field(s) in row " + rowNumber);
        }
        if (username == null) {
            username = registrationNumber.toLowerCase(); // adjust to your own naming convention if needed
        }
        if (userRepo.existsByUsername(username)) {
            throw new DuplicateResourceException("Username '" + username + "' already exists");
        }
        if (userRepo.existsByEmail(email)) {
            throw new DuplicateResourceException("Email '" + email + "' already exists");
        }
        if (studentRepo.existsByRegistrationNumber(registrationNumber)) {
            throw new DuplicateResourceException("Registration number '" + registrationNumber + "' already exists");
        }

        String tempPassword = ExcelHelper.generateTempPassword();

        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(tempPassword));
        user.setRole(Role.STUDENT);
        user.setMustChangePassword(true); // forces the student to set their own password on first login
        user = userRepo.save(user);

        Student student = new Student();
        student.setRegistrationNumber(registrationNumber);
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setPhone(phone);
        student.setDepartment(department);
        student.setProgram(program);
        student.setUser(user);
        studentRepo.save(student);

        return BulkImportRowResultDTO.builder()
                .rowNumber(rowNumber)
                .success(true)
                .message("Created")
                .generatedUsername(username)
                .generatedPassword(tempPassword)
                .build();
    }
}