package G50.entity;

import G50.entity.template.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class Attachment extends AbstractEntity {


    @Column(columnDefinition = "text",name = "original_fileName")
    private String originalFileName;

    @Column(name = "content_type")
    private String contentType;

    private Long size;

    @Column(columnDefinition = "text")
    private String path;
}
