package com.sudoworx.finance_ai_advisor.config;

import javax.sql.DataSource;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PgVectorConfig {

    @Bean(name = "pgvectorDataSource")
    @ConfigurationProperties(prefix = "spring.pgvector")
    public DataSource pgvectorDataSource() {
        return DataSourceBuilder.create()
            .build();
    }
}

