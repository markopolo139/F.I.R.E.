package mskswwmz.f_i_r_e.infrastructure.services.base;

import lombok.AllArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import mskswwmz.f_i_r_e.infrastructure.exceptions.EntityAlreadyExistsException;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.base.BaseEntity;

@AllArgsConstructor
public abstract class BaseService<TEntity extends BaseEntity, TRepository extends JpaRepository<TEntity, Integer>> {
    protected final TRepository repository;

    @Transactional
    public TEntity create(TEntity entity) {
        if (entity.getId() != null && repository.existsById(entity.getId())) {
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
