package G50.service;

import G50.dto.AttendanceDto;
import G50.entity.Attendance;
import G50.entity.Lesson;
import G50.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceServiceImpl implements AttendanceService {
    public final DataSource dataSource;

    @Override
    public List<AttendanceDto> read() {
        EntityManager entityManager = dataSource.getEntityManager();
        List<Attendance> attendances = entityManager.createQuery("select a from Attendance a", Attendance.class).getResultList();
        return attendances.stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public AttendanceDto readById(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Attendance attendance = entityManager.find(Attendance.class, id);
        if (Objects.isNull(attendance)) {
            throw new EntityNotFoundException("Attendance with id " + id + " not found");
        }
        return toDto(attendance);
    }

    @Override
    public AttendanceDto create(AttendanceDto attendanceDto) {
        EntityManager entityManager = dataSource.getEntityManager();
        entityManager.getTransaction().begin();
        Student student = entityManager.find(Student.class, attendanceDto.getStudentId());
        Lesson lesson = entityManager.find(Lesson.class, attendanceDto.getLessonId());
        if (Objects.isNull(student) || Objects.isNull(lesson)) {
            throw new EntityNotFoundException("Student or Lesson id not found");
        }
        Attendance attendance = new Attendance(
                attendanceDto.isAttend(),
                student,
                lesson
        );
        entityManager.persist(attendance);
        entityManager.getTransaction().commit();

        return toDto(attendance);
    }

    @Override
    public AttendanceDto update(AttendanceDto attendanceDto, Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Attendance attendance = entityManager.find(Attendance.class, id);
        if (Objects.isNull(attendance)) {
            throw new EntityNotFoundException("Attendance with id " + id + " not found");
        }
        attendance.setAttend(attendanceDto.isAttend());
        attendance.getStudent().setId(attendanceDto.getStudentId());
        attendance.getLesson().setId(attendanceDto.getLessonId());
        return toDto(attendance);
    }

    @Override
    public void delete(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Attendance attendance = entityManager.find(Attendance.class, id);
        if (Objects.isNull(attendance)) {
            throw new EntityNotFoundException("Attendance with id " + id + " not found");
        }
        entityManager.getTransaction().begin();
        entityManager.remove(attendance);
        entityManager.getTransaction().commit();
    }

    public AttendanceDto toDto(Attendance attendance) {
        return new AttendanceDto(
                attendance.getId(),
                attendance.getCreatedAt(),
                attendance.isAttend(),
                attendance.getStudent() != null ? attendance.getStudent().getId() : null,
                attendance.getLesson() != null ? attendance.getLesson().getId() : null
        );
    }
}
