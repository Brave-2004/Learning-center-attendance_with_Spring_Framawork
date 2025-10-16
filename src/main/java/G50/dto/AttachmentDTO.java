package G50.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AttachmentDTO {
    private Integer id;

    private String originalFileName;

    private String contentType;

    private Long size;

    private String path;
}
