package G50.service;

//import G50.dto.LoginDTO;
import G50.entity.User;
import G50.security.JWTService;
import G50.security.JWTService;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class   AuthService implements UserDetailsService {
    private final DataSource dataSource;
    private final PasswordEncoder passwordEncoder;
    private final JWTService jwtService;

    @Override
    public User loadUserByUsername(String username) {
        EntityManager entityManager = dataSource.getEntityManager();
        User user = entityManager.createQuery("from users where username=:username", User.class)
                .setParameter("username", username)
                .getSingleResult();
        return user;
    }

//    public static void main(String[] args) {
//        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
//        System.out.println(passwordEncoder.encode("0926"));
//    }

}
