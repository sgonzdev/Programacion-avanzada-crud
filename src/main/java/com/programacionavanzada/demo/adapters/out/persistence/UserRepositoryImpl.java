package com.programacionavanzada.demo.adapters.out.persistence;

import com.programacionavanzada.demo.domain.User;
import com.programacionavanzada.demo.ports.out.UserRepositoryPort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class UserRepositoryImpl implements UserRepositoryPort {

    private final SpringDataUserRepository repository;

    public UserRepositoryImpl(SpringDataUserRepository repository) {
        this.repository = repository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = new UserEntity();
        entity.setId(user.getId());
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        UserEntity saved = repository.save(entity);
        return new User(saved.getId(), saved.getName(), saved.getEmail());
    }

    @Override
    public List<User> findAll() {
        return repository.findAll()
                .stream()
                .map(e -> new User(e.getId(), e.getName(), e.getEmail()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> findById(Long id) {
        return repository.findById(id)
                .map(e -> new User(e.getId(), e.getName(), e.getEmail()));
    }

    @Override
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}

// Interfaz Spring Data
interface SpringDataUserRepository extends org.springframework.data.jpa.repository.JpaRepository<UserEntity, Long> {}