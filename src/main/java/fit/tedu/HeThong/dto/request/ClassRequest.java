package fit.tedu.HeThong.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClassRequest {
    @NotBlank
    private String className;
    private String grade;
    private String schoolYear;
    private Long teacherId;
}
