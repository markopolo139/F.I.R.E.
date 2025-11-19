package mskswwmz.f_i_r_e.infrastructure.services.base;

import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import mskswwmz.f_i_r_e.infrastructure.exceptions.EntityAlreadyExistsException;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@Log4j2
@AllArgsConstructor
public abstract class BaseService<TEntity extends BaseEntity, TRepository extends JpaRepository<TEntity, Integer>> {
    protected final TRepository repository;

    @Transactional
    public TEntity create(TEntity entity) {
        if (entity.getId() != null && repository.existsById(entity.getId())) {
            log.error("Entity with id {} already exists, entity class {}", entity.getId(), entity.getClass());
            throw new EntityAlreadyExistsException(entity.getId());
        }
        TEntity savedEntity = repository.save(entity);
        onAfterCreate(savedEntity);
        return savedEntity;
    }

    @Transactional
    public void delete(Integer id) {
        if (!repository.existsById(id)) return;

        repository.deleteById(id);
        onAfterDelete(id);
    }

    protected void onAfterCreate(TEntity entity) {
    }

    protected void onAfterDelete(Integer id) {
    }
}
