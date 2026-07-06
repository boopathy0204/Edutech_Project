package edutech.project.util;

import org.springframework.stereotype.Component;
@Component
public class GradeUtil {
    public String calculateLetterGrade(Double percentage) {
        if (percentage >= 90)
            return "O";
        if (percentage >= 80)
            return "A";
        if (percentage >= 70)
            return "B";
        if (percentage >= 60)
            return "C";
        return "D";
    }
}

