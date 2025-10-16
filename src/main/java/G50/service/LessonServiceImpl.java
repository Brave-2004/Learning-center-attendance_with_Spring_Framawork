package G50.service;

import G50.dto.LessonDto;
import G50.entity.Group;
import G50.entity.Lesson;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {
    public final DataSource dataSource;

    @Override
    public List<LessonDto> read() {
        EntityManager entityManager = dataSource.getEntityManager();
        List<Lesson> lessons = entityManager.createQuery("select l from Lesson l", Lesson.class).getResultList();
        return lessons.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public LessonDto read(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Lesson lesson = entityManager.find(Lesson.class, id);
        if (Objects.isNull(lesson)) {
            throw new EntityNotFoundException("Lesson with id " + id + " not found");
        }
        return toDto(lesson);
    }

    @Override
    public LessonDto create(LessonDto lessonDto) {
        EntityManager entityManager = dataSource.getEntityManager();
        entityManager.getTransaction().begin();
        Group groupId = entityManager.find(Group.class, lessonDto.getGroupId());
        if (Objects.isNull(groupId)) {
            throw new EntityNotFoundException("Group with id " + lessonDto.getGroupId() + " not found");
        }

        Lesson lesson = new Lesson(
                lessonDto.getStartDateTime(),
                lessonDto.getEndDateTime(),
                lessonDto.getTitle(),
                lessonDto.getDescription(),
                groupId
        );
        entityManager.persist(lesson);
        entityManager.getTransaction().commit();

        return toDto(lesson);
    }

    @Override
    public LessonDto update(LessonDto lessonDto, Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Lesson lesson = entityManager.find(Lesson.class, id);
        Group group = entityManager.find(Group.class, lessonDto.getGroupId());
        if (Objects.isNull(lesson)) {
            throw new EntityNotFoundException("Lesson with id " + id + " not found");
        }
        lesson.setTitle(lessonDto.getTitle());
        lesson.setDescription(lessonDto.getDescription());
        lesson.setStartDateTime(lessonDto.getStartDateTime());
        lesson.setEndDateTime(lessonDto.getEndDateTime());
        lesson.setGroup(group);
        entityManager.getTransaction().begin();
        entityManager.persist(lesson);
        entityManager.getTransaction().commit();

        return toDto(lesson);
    }

    @Override
    public void delete(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Lesson lesson = entityManager.find(Lesson.class, id);
        entityManager.getTransaction().begin();
        if (Objects.isNull(lesson)) {
            throw new EntityNotFoundException("Lesson with id " + id + " not found");
        }
        entityManager.remove(lesson);
        entityManager.getTransaction().commit();
    }


    public LessonDto toDto(Lesson lesson) {
        return new LessonDto(
                lesson.getId(),
                lesson.getCreatedAt(),
                lesson.isDeleted(),
                lesson.getStartDateTime(),
                lesson.getEndDateTime(),
                lesson.getTitle(),
                lesson.getDescription(),
                lesson.getGroup() != null ? lesson.getGroup().getId() : null
        );
    }
}
