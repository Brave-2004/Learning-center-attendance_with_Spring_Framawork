package G50.service;

import G50.dto.StudentDto;
import G50.entity.Group;
import G50.entity.Student;
import G50.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    public final DataSource dataSource;
    public  final PasswordEncoder passwordEncoder;

    @Override
    public List<StudentDto> read() {
        EntityManager entityManager = dataSource.getEntityManager();
        List<Student> students = entityManager.createQuery("from Student", Student.class).getResultList();
        return students.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public StudentDto read(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Student student = entityManager.find(Student.class, id);
        if (Objects.isNull(student)) {
            throw new EntityNotFoundException("Student with id " + id + " not found");
        }
        return toDTO(student);
    }

    @Override
    public StudentDto create(StudentDto studentDto) {
        EntityManager entityManager = dataSource.getEntityManager();
        entityManager.getTransaction().begin();
        Group group = entityManager.find(Group.class, studentDto.getGroupId());
        if(Objects.isNull(group)){
            throw new EntityNotFoundException("Group with id " + studentDto.getGroupId() + " not found");
        }
        Student student = new Student(
                studentDto.getFirstName(),
                studentDto.getLastName(),
                studentDto.getBirthDate(),
                group
        );
        entityManager.persist(student);
        entityManager.getTransaction().commit();
        return toDTO(student);
    }



    @Override
    public StudentDto update(StudentDto studentDto,Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        entityManager.getTransaction().begin();
        Student student = entityManager.find(Student.class, studentDto.getId());
        student.setFirstName(studentDto.getFirstName());
        student.setLastName(studentDto.getLastName());
        student.setBirthDate(studentDto.getBirthDate());
        student.setGroup(student.getGroup());
        entityManager.merge(student);
        entityManager.getTransaction().commit();
        return toDTO(student);
    }

    @Override
    public void delete(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Student student = entityManager.find(Student.class, id);
        if (Objects.isNull(student)) {
            throw new EntityNotFoundException("Student with id " + id + " not found");
        }
        entityManager.getTransaction().begin();
        entityManager.remove(student);
        entityManager.getTransaction().commit();
    }
    private StudentDto toDTO(Student student) {
        StudentDto studentDto;
        studentDto = new StudentDto(
                student.getId(),
                student.getCreatedAt(),
                student.getFirstName(),
                student.getLastName(),
                student.getBirthDate(),
                student.getGroup() != null ? student.getGroup().getId() : null        );
        return studentDto;
    }
}
