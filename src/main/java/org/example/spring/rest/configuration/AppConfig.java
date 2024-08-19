package org.example.spring.rest.configuration;

import com.mchange.v2.c3p0.ComboPooledDataSource;
import org.example.spring.rest.exception.SrException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import org.springframework.orm.hibernate5.LocalSessionFactoryBean;
import org.springframework.transaction.annotation.EnableTransactionManagement;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import javax.sql.DataSource;
import java.beans.PropertyVetoException;
import java.util.Objects;
import java.util.Properties;

@Configuration
@ComponentScan(basePackages = "org.example.spring.rest")
@EnableWebMvc
@EnableTransactionManagement
public class AppConfig {
    @Bean
    public DataSource dataSource() {
        var ds = new ComboPooledDataSource();
        try {
            ds.setDriverClass("com.mysql.cj.jdbc.Driver");
            ds.setJdbcUrl("jdbc:mysql://localhost:3306/my_db?useSSL=false&serverTimezone=UTC");
            ds.setUser("bestuser");
            ds.setPassword("bestuser");
        } catch (PropertyVetoException e) {
            throw new SrException("Failed to create c3p0.ComboPooledDataSource", e);
        }
        return ds;
    }

    @Bean
    public LocalSessionFactoryBean localSessionFactoryBean() {
        var sf = new LocalSessionFactoryBean();
        sf.setDataSource(dataSource());
        sf.setPackagesToScan("org.example.spring.rest");
        var properties = new Properties();
        properties.setProperty("hibernate.dialect", "org.hibernate.dialect.MySQLDialect");
        properties.setProperty("hibernate.show_sql", "true");
        sf.setHibernateProperties(properties);
        return sf;
    }

    @Bean
    public HibernateTransactionManager transactionManager() {
        return new HibernateTransactionManager(Objects.requireNonNull(localSessionFactoryBean().getObject()));
    }
}
