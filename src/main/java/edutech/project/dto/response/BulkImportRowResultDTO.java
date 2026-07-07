package edutech.project.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class BulkImportRowResultDTO {
    private int rowNumber;
    private boolean success;
    private String message;
    private String generatedUsername;
    // Shown ONCE in this response so the admin can hand it out - never stored or logged in plaintext.
    private String generatedPassword;
}