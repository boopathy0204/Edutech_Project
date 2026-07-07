package edutech.project.controller;

import edutech.project.dto.request.AdminStaffRequestDTO;
import edutech.project.dto.response.AdminStaffResponseDTO;
import edutech.project.service.AdminStaffService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Only an existing admin can create/manage other admin accounts.
@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/admin-staff")
public class AdminStaffController {

    @Autowired
    private AdminStaffService adminStaffService;

    @PostMapping
    public ResponseEntity<AdminStaffResponseDTO> createAdminStaff(@Valid @RequestBody AdminStaffRequestDTO request) {
        AdminStaffResponseDTO response = adminStaffService.createAdminStaff(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<AdminStaffResponseDTO>> getAllAdminStaff() {
        return ResponseEntity.ok(adminStaffService.getAllAdminStaff());
    }

    @GetMapping("/{adminId}")
    public ResponseEntity<AdminStaffResponseDTO> getAdminStaffById(@PathVariable Long adminId) {
        return ResponseEntity.ok(adminStaffService.getAdminStaffById(adminId));
    }

    @PutMapping("/{adminId}")
    public ResponseEntity<AdminStaffResponseDTO> updateAdminStaff(@PathVariable Long adminId,
                                                                  @Valid @RequestBody AdminStaffRequestDTO request) {
        return ResponseEntity.ok(adminStaffService.updateAdminStaff(adminId, request));
    }

    @DeleteMapping("/{adminId}")
    public ResponseEntity<String> deleteAdminStaff(@PathVariable Long adminId) {
        adminStaffService.deleteAdminStaff(adminId);
        return ResponseEntity.ok("Deleted successfully");
    }
}