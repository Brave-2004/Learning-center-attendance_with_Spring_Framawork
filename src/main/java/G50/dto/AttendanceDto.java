package G50.dto;

import G50.entity.Lesson;
import G50.entity.Student;
import jakarta.persistence.FetchType;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AttendanceDto {
    private Integer id;

    private Timestamp createdAt;

    private boolean attend;

    private Integer studentId; // reference to Student entity
    private Integer lessonId;  // reference to Lesson entity
}
