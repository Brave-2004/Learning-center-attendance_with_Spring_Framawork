package G50.service;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.springframework.stereotype.Component;

@Component
public class DataSource {
private final EntityManagerFactory entityManagerFactory;
    public DataSource() {
        entityManagerFactory = Persistence.createEntityManagerFactory("attendence_db");
    }

    public EntityManager getEntityManager() {
        return entityManagerFactory.createEntityManager();
    }
}
