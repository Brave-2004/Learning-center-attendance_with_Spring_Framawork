package G50.entity;

import G50.entity.template.AbstractEntity;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.SQLRestriction;

import java.sql.Timestamp;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity(name = "groups")
@SQLDelete(sql = "update groups set deleted = true where id=?")
@SQLRestriction(value = "deleted=false")
public class Group extends AbstractEntity {

    private String name;

    @Column(columnDefinition = "text")
    private String description;

    private Long prize;

    private boolean active;

    @ManyToOne(fetch = FetchType.LAZY)
    private User teacher;


    @Column(name = "finished_at")
    private Timestamp finishedAt;


}
