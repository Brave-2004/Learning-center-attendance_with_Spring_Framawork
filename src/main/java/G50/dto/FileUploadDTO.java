package G50.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class FileUploadDTO {
    private  String data;
    private MultipartFile image;
    private MultipartFile homework;
}
