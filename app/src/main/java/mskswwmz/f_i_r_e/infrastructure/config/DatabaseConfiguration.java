package mskswwmz.f_i_r_e.infrastructure.config;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;

import javax.sql.DataSource;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Configuration
public class DatabaseConfiguration {

    public DatabaseConfiguration(DataSource mDataSource, Environment env) {
    }
}
