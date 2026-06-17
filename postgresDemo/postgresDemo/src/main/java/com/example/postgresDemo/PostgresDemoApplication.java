package com.example.postgresDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PostgresDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PostgresDemoApplication.class, args);
	}

}
// In pg admin 4 connect and click databases. Create a new database named "now" because we have given that
// name "now" in the application.properties. In that schemas, under tables we can see the "name" after
// running this program. In postman we can post data and can see it in pg admin 4 by right clicking
// tables and choosing query tools and giving the command "select* from name;".