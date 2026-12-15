package com.parking.api.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class DBConfig {


    @Value("")
    private String dbUrl;

    @Value("")
    private String password;

    @Value("")
    private String userName;


   public DataSource dataSource(){
       HikariConfig postgresConfig = new HikariConfig();

       postgresConfig.setJdbcUrl(dbUrl);
       postgresConfig.setPassword(password);
       postgresConfig.setUsername(userName);
       postgresConfig.setConnectionTestQuery("select 1");
       postgresConfig.setConnectionTimeout(10000);

       return new HikariDataSource();
    }



}

