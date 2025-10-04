package mskswwmz.f_i_r_e.app.config;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.io.FileSystemResourceLoader;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

import javax.sql.DataSource;

@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@Configuration
public class DatabaseConfiguration {
    DataSource mDataSource;

    public DatabaseConfiguration(DataSource mDataSource, Environment env) {
        this.mDataSource = mDataSource;

        String url = env.getProperty("spring.datasource.url", "");
        String script;

        if (url.contains("postgresql")) {
            script = "./schema/postgres.sql";
        } else {
            script = "./schema/mariadb.sql";
        }

        FileSystemResourceLoader loader = new FileSystemResourceLoader();
        ResourceDatabasePopulator populator = new ResourceDatabasePopulator(loader.getResource(script));
        populator.execute(this.mDataSource);
    }
}
