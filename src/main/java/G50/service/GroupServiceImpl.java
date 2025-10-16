package G50.service;

import G50.dto.GroupDTO;
import G50.entity.Group;
import G50.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GroupServiceImpl implements GroupService {
    public final DataSource dataSource;

    @Override
    public List<GroupDTO> read() {
        EntityManager entityManager = dataSource.getEntityManager();
        List<Group> groups = entityManager.createQuery("from groups", Group.class).getResultList();
        return groups.stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public GroupDTO read(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        Group group = entityManager.find(Group.class, id);
        if (Objects.isNull(group)) {
            throw new EntityNotFoundException("Group with id " + id + " not found");
        }
        return toDTO(group);
    }

    @Override
    public GroupDTO create(GroupDTO groupDTO) {
        EntityManager entityManager = dataSource.getEntityManager();
        User teacher = entityManager.find(User.class, groupDTO.getTeacherId());
        entityManager.getTransaction().begin();
        if (Objects.isNull(teacher)) {
            throw new EntityNotFoundException("User with id " + groupDTO.getTeacherId() + " not found");
        }
        Group group = new Group(
                groupDTO.getName(),
                groupDTO.getDescription(),
                groupDTO.getPrize(),
                groupDTO.isActive(),
                teacher,
                groupDTO.getFinishedAt()
        );
        entityManager.persist(group);
        entityManager.getTransaction().commit();
        return toDTO(group);
    }

    @Override
    public GroupDTO update(GroupDTO groupDTO, Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        entityManager.getTransaction().begin();
        Group group = entityManager.find(Group.class, id);
        if (Objects.isNull(group)) {
            throw new EntityNotFoundException("Group with id " + id + " not found");
        }
        group.setName(groupDTO.getName());
        group.setDescription(groupDTO.getDescription());
        group.setPrize(groupDTO.getPrize());
        group.setActive(groupDTO.isActive());
        group.setFinishedAt(groupDTO.getFinishedAt());
        entityManager.merge(group);
        entityManager.getTransaction().commit();
        return toDTO(group);
    }

    @Override
    public void delete(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        entityManager.getTransaction().begin();
        Group group = entityManager.find(Group.class, id);
        if (Objects.isNull(group)) {
            throw new EntityNotFoundException("Group with id " + id + " not found");
        }
        entityManager.remove(group);
        entityManager.getTransaction().commit();
    }

    public GroupDTO toDTO(Group group) {
        GroupDTO groupDTO = new GroupDTO(
                group.getId(),
                group.getCreatedAt(),
                group.isDeleted(),
                group.getName(),
                group.getDescription(),
                group.getPrize(),
                group.isActive(),
                group.getTeacher() != null ? group.getTeacher().getId() : null,
                group.getFinishedAt()
        );
        return groupDTO;
    }
}
