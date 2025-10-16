package G50.dto;

import G50.entity.User;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.sql.Timestamp;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class GroupDTO {
    private Integer id;

    private Timestamp createdAt;

    private boolean deleted;

    private String name;

    private String description;

    private Long prize;

    private boolean active;

    private Integer teacherId;

    private Timestamp finishedAt;
}
