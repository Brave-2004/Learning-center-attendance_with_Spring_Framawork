package G50.service;

import G50.dto.UserDto;
import G50.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    public final DataSource  dataSource;
    public  final PasswordEncoder passwordEncoder;

    @Override
    public List<UserDto> read() {
        EntityManager entityManager = dataSource.getEntityManager();
        List<User> users = entityManager.createQuery(" from users", User.class).getResultList();

        List<UserDto> userDtoList = users.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return userDtoList;
    }

    @Override
    public UserDto read(Integer id) {
        User user = dataSource.getEntityManager().find(User.class, id);
        if (Objects.isNull(user)) {
            throw new RuntimeException("User not found");
        }

        return toDTO(user);
    }

    @Override
    public UserDto create(UserDto userDto) {
        EntityManager entityManager = dataSource.getEntityManager();
        List<User> users = entityManager.createQuery("from users  where username=:username",User.class)
                .setParameter("username", userDto.getUsername()).getResultList();

        if (!users.isEmpty()) {
            throw new RuntimeException("User already exists"+userDto.getUsername());
        }
        entityManager.getTransaction().begin();
        User user = new User(
                userDto.getFirstName(),
                userDto.getLastName(),
                userDto.getUsername(),
                passwordEncoder.encode(userDto.getPassword()),
                userDto.getRole()
        );
        entityManager.persist(user);
        entityManager.getTransaction().commit();
        userDto.setId(user.getId());

        return userDto;
    }

    @Override
    public UserDto update(Integer id, UserDto userDto) {
        EntityManager entityManager = dataSource.getEntityManager();
        User user = dataSource.getEntityManager().find(User.class, id);
        if (Objects.isNull(user)) {
            throw new RuntimeException("User not found");
        }
        List<User> users = entityManager.createQuery("from users u  where u.username=:username and id<>:id", User.class)
                .setParameter("username", userDto.getUsername())
                .setParameter("id", id).getResultList();
        if (!users.isEmpty()) {
            throw new RuntimeException("User already exists"+userDto.getUsername());
        }

        entityManager.getTransaction().begin();
        user.setFirstName(userDto.getFirstName());
        user.setLastName(userDto.getLastName());
        user.setUsername(userDto.getUsername());
        user.setPassword(passwordEncoder.encode(userDto.getPassword()));
        user.setRole(userDto.getRole());
        entityManager.merge(user);
        entityManager.getTransaction().commit();

        return toDTO(user);
    }

    @Override
    public void delete(Integer id) {
        EntityManager entityManager = dataSource.getEntityManager();
        User user = entityManager.find(User.class, id);
        if (Objects.isNull(user)) {
            throw new RuntimeException("User not found");
        }
        entityManager.getTransaction().begin();
        entityManager.remove(user);
        entityManager.getTransaction().commit();
    }

    private UserDto toDTO(User user) {
        return new UserDto(
                user.getId(),
                user.getCreatedAt(),
                user.getFirstName(),
                user.getLastName(),
                user.getUsername(),
                user.getPassword(),
                user.getRole()
        );
    }
}
