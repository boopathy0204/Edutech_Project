package edutech.project.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AdminStaffRequestDTO {
    @NotBlank(message = "EmployeeCode is required")
    private String employeeCode;
    @NotBlank(message = "department is required")
    private String department;
    @NotBlank(message = "designation is required")
    private String designation;
    @NotNull(message = "User Id is required")
    private Long userId;
}
