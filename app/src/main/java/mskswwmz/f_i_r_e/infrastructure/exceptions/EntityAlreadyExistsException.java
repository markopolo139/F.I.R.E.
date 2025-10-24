package mskswwmz.f_i_r_e.infrastructure.exceptions;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

@Getter
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class EntityAlreadyExistsException extends RuntimeException {
    Integer entityId;

    public EntityAlreadyExistsException(Integer entityId) {
        super("Entity already exists with id: " + entityId);
        this.entityId = entityId;
    }
}