package com.irlix.presentation3.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

/**
 * Create by dmitry on 27.07.2024
 *
 * @author : Dmitry Chernikov
 * @date : 27.07.2024
 * @project : ConfectioneryFactory
 * Класс OwnerDao
 */
@Configuration
@ComponentScan(basePackages = "com.irlix.presentation3")
@PropertySource("classpath:application.yml")
//@EnableConfigurationProperties
//@EnableAutoConfiguration
public class SpringConfig {

/*    @Bean
    public DataSourceInitializer dataSourceInitializer(DataSource dataSource) {
        ResourceDatabasePopulator databasePopulator = new ResourceDatabasePopulator();
        //databasePopulator.addScript(new ClassPathResource("schema.sql"));
        //databasePopulator.addScript(new ClassPathResource("data.sql"));

        DataSourceInitializer initializer = new DataSourceInitializer();
        initializer.setDataSource(dataSource);
        initializer.setDatabasePopulator(databasePopulator);

        return initializer;
    }

    @Bean
    public DataSource dataSource() {
        return DataSourceBuilder.create()
                .driverClassName("org.postgresql.Driver")
                .url("jdbc:postgresql://localhost:5432/factory")
                .username("admin")
                .password("admin")
                .build();
    }*/
}
