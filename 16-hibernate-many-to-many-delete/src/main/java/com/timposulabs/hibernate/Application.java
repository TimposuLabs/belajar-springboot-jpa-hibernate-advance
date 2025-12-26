package com.timposulabs.hibernate;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.timposulabs.hibernate.dao.SchoolDAO;
import com.timposulabs.hibernate.entity.Classes;
import com.timposulabs.hibernate.entity.Course;
import com.timposulabs.hibernate.entity.Grade;
import com.timposulabs.hibernate.entity.Student;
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
			
//			deleteClasses(dao);
			
//			findTeacher(dao);
			
//			deleteTeacher(dao); // delete bi-directional (Cascade ALL)
			
//			createClassWithStudent(dao);
			
//			findClassWithStudent(dao);		
			
//			findStudentByClassesId(dao);
			
//			findClassesWithStudentsJoinFetch(dao);
			
//			updateClasses(dao);
//			
//			updateStudent(dao);
			
//			deleteClasses(dao);
//			
//			deleteStudent(dao);
			
//			createStudentWithGrade(dao);
			
//			findStudentAndGrade(dao);
			
//			deleteStudentAndGrade(dao);
			
//			createStudentAndCourse(dao);
			
//			findStudentAndCourse(dao);
//			
//			findCourseAndStudent(dao);
			
//			addMoreStudentForCourse(dao);
			
//			deleteStudent(dao);
			
			deleteCourse(dao);
			
		};
	}

	private void deleteCourse(SchoolDAO dao) {
		int id = 3;
		dao.deleteCourseById(id);
	}

	private void addMoreStudentForCourse(SchoolDAO dao) {
		int id = 3;
		Course course = dao.findCourseAndStudentByCourseId(id);
		
		Student student1 = new Student("Ibnu", "Jamil");
		Student student2 = new Student("Tora", "Sudiro");
		
		course.addStudent(student1);
		course.addStudent(student2);
		
		dao.update(course);
		
		System.out.println("Update course: " + course);
		System.out.println("Student of course: " + course.getStudents());
	}

	private void findCourseAndStudent(SchoolDAO dao) {
		int id = 5;
		Course course = dao.findCourseAndStudentByCourseId(id);
		
		System.out.println("Load course: " + course);
		System.out.println("student of course: : " + course.getStudents());
	}

	private void findStudentAndCourse(SchoolDAO dao) {
		int id = 1;
		Student student = dao.findStudentAndCourseByStudentId(id);
		
		System.out.println("Load student: " + student);
		System.out.println("student course: " + student.getCourses());
	}

	private void createStudentAndCourse(SchoolDAO dao) {
		Student student1 = new Student("Abu", "Nawas");
		
		Course course1 = new Course("Bahasa Arab");
		Course course2 = new Course("Sejarah");
		
		student1.addCourse(course1);
		student1.addCourse(course2);
		
		dao.saveStudent(student1);
		
		System.out.println("Save Student 1  = " + student1);
		System.out.println("Student 1 Course= " + student1.getCourses());
	}

	private void deleteStudentAndGrade(SchoolDAO dao) {
		int id = 4;
		
		dao.deleteStudentById(id);
		System.out.println("Delete Student by id = " + id);
	}

	private void findStudentAndGrade(SchoolDAO dao) {
		int id = 4;
		Student student = dao.findStudentAndGradeByStudentId(id);
		
		System.out.println("Get Student= " + student);
		System.out.println("Get Grade Student= " + student.getGrades());
	}

	private void createStudentWithGrade(SchoolDAO dao) {
		Student student = new Student("Shino", "Aburame");
		
		student.addGrade(new Grade(null, "Matematika", 80.5));
		student.addGrade(new Grade(null, "Pendidikan Jasmani", 87.5));
		student.addGrade(new Grade(null, "Biologi", 90.2));
	
		dao.saveStudentWithGrade(student);
		
		System.out.println("Saved Student");
		System.out.println("Student: " + student);
		System.out.println("Grade: " + student.getGrades());
	}

	private void deleteStudent(SchoolDAO dao) {
		int id = 3;
		dao.deleteStudentById(id);		
	}

	private void updateStudent(SchoolDAO dao) {
		int id = 3;
		
		Student student = dao.findStudentById(id);
		student.setFirstName("Rock");
		student.setLastName("Lee");
		dao.updateStudent(student);
	}

	private void updateClasses(SchoolDAO dao) {
		int id = 4;
		
		Classes classes = dao.findClassesByIdJoinFetch(id);
		classes.setClassName("Kelas 12");
		dao.updateClasses(classes);		
	}

	private void findClassesWithStudentsJoinFetch(SchoolDAO dao) {
		int id = 4;
		
		Classes classes = dao.findClassesByIdJoinFetch(id);
		
		System.out.println("Kelas: " + classes);
		System.out.println("Daftar siswa: " + classes.getStudents());
	}

	private void findStudentByClassesId(SchoolDAO dao) {
		int id = 4;
		Classes classes = dao.findClassById(id);
		
		System.out.println("Kelas: " + classes);
		System.out.println("Daftar siswa: " + classes.getStudents());	
		
		// find student by classes
		List<Student> students = dao.findStudentByClassId(id);
		classes.setStudents(students);
		
		System.out.println("Menampilkan siswa berdasarkan id Kelas: " + id + ", :" + classes.getStudents());
	}

	private void findClassWithStudent(SchoolDAO dao) {
		int id = 4;
		Classes classes = dao.findClassById(id);
		
		System.out.println("Kelas: " + classes);
		System.out.println("Daftar siswa: " + classes.getStudents());
	}

	private void createClassWithStudent(SchoolDAO dao) {
		Teacher teacher = new Teacher(null, "Hatake", "Kakashi");
		
		Classes class10 = new Classes(null, "Kelas 10", teacher);
		
		Student naruto = new Student("Uzumaki", "Naruto");
		Student sasuke = new Student("Uciha", "Sazuke");
		Student sakura = new Student("Haruno", "Sakura");
		
		class10.add(naruto);
		class10.add(sasuke);
		class10.add(sakura);
		
		dao.saveClasses(class10);
		
		System.out.println("Saved classes: " + class10);
		System.out.println("List student: " + class10.getStudents());
	}

	private void deleteTeacher(SchoolDAO dao) {
		Integer id = 2;
		dao.deleteTeacherById(id);
		System.out.println("Teacher deleted with id " + id);		
	}

	private void deleteClasses(SchoolDAO dao) {
		Integer id = 4;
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
