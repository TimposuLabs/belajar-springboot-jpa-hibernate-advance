package com.timposulabs.hibernate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.timposulabs.hibernate.dao.SchoolDAO;
import com.timposulabs.hibernate.entity.Classes;
import com.timposulabs.hibernate.entity.Teacher;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	// Bean ini akan dieksekusi di command line
	@Bean
	public CommandLineRunner commandLineRunner(SchoolDAO dao) {
		return runner -> {
			createTeacher(dao);
		};
	}

	private void createTeacher(SchoolDAO dao) {
		Teacher teacher = new Teacher(null, "Andi", "Fahrum");
		
		Classes class12 = new Classes(null, "Kelas 11", teacher);
		
		dao.saveClasses(class12);
	}
}
