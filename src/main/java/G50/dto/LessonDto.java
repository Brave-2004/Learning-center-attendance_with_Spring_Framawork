package G50.dto;

import G50.entity.Group;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class LessonDto {
    private Integer id;

    private Timestamp createdAt;

    private boolean deleted;

    private Timestamp startDateTime;

    private Timestamp endDateTime;

    private String title;

    private String description;

    private Integer groupId;
}
