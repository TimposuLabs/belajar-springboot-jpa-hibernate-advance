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
			
			deleteClasses(dao);
			
//			findTeacher(dao);
			
//			deleteTeacher(dao); // delete bi-directional (Cascade ALL)
			
		};
	}

	private void deleteTeacher(SchoolDAO dao) {
		Integer id = 2;
		dao.deleteTeacherById(id);
		System.out.println("Teacher deleted with id " + id);		
	}

	private void deleteClasses(SchoolDAO dao) {
		Integer id = 3;
		dao.deleteClassesById(id);
		System.out.println("Classes deleted with id " + id);
	}
	
	private void findClasses(SchoolDAO dao) {
		Integer id = 1;
		Classes classes = dao.findClassById(id);
		System.out.println("Classes found = " + classes);
	}

	private void createClasses(SchoolDAO dao) {
		Teacher teacher = new Teacher(null, "Inti", "Astuti");
		
		Classes class12 = new Classes(null, "Kelas 12", teacher);
		
		dao.saveClasses(class12);
	}
	
	private void findTeacher(SchoolDAO dao) {
		Integer id = 2;
		Teacher teacher = dao.findTeacherById(id);
		System.out.println("Teacher found = " + teacher);
		System.out.println("Teacher Class detail = " + teacher.getClasses());
	}
}
