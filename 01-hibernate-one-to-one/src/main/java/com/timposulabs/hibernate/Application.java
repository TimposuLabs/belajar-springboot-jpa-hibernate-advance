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
//			createClasses(dao);
			
//			findClasses(dao);
			
			updateClasses(dao);
			
//			deleteClasses(dao);
		};
	}

	private void updateClasses(SchoolDAO dao) {
		Integer id = 1;
		Classes classes = dao.findClassById(id);
		
		classes.setClassName("Kelas 9");
		dao.updateClasses(classes);
	}

	private void deleteClasses(SchoolDAO dao) {
		Integer id = 1;
		dao.deleteClassesById(id);
		System.out.println("Classes deleted with id " + id);
	}
	
	private void findClasses(SchoolDAO dao) {
		Integer id = 1;
		Classes classes = dao.findClassById(id);
		System.out.println("Classes found = " + classes);
	}

	private void createClasses(SchoolDAO dao) {
		Teacher teacher = new Teacher("Andi", "Fahrum");
		
		Classes class12 = new Classes("Kelas 11");
		class12.setTeacher(teacher);
		
		dao.saveClasses(class12);
	}
}
