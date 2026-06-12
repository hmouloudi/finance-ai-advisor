package com.sudoworx.finance_ai_advisor.config;

import javax.sql.DataSource;

import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration
public class PgVectorConfig {

    @Bean(name = "pgJdbcTemplate")
    public JdbcTemplate pgJdbcTemplate(
        @Qualifier("pgVectorDataSource") DataSource dataSource
    ) {
        return new JdbcTemplate(dataSource);
    }

    @Bean
    public PgVectorStore pgVectorStore(@Qualifier("pgJdbcTemplate") JdbcTemplate jdbcTemplate,
                                       EmbeddingModel embeddingModel) {
        return PgVectorStore
            .builder(jdbcTemplate, embeddingModel).build();
    }

    @Bean(name = "pgVectorDataSource")
    @ConfigurationProperties(prefix = "spring.pgvector")
    public DataSource pgVectorDataSource() {
        return DataSourceBuilder.create()
            .build();
    }
}

