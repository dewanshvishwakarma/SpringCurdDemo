package com.DV.SpringCurdDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import javax.sql.DataSource;

@SpringBootApplication
public class SpringCurdDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringCurdDemoApplication.class, args);
        System.out.println("hello brother");
	}



}
