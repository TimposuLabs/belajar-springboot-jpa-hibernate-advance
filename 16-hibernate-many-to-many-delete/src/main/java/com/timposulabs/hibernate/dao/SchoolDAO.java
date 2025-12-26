package com.timposulabs.hibernate.dao;

import java.util.List;

import com.timposulabs.hibernate.entity.Classes;
import com.timposulabs.hibernate.entity.Course;
import com.timposulabs.hibernate.entity.Student;
import com.timposulabs.hibernate.entity.Teacher;

public interface SchoolDAO {

	void saveClasses(Classes classes);
	
	Classes findClassById(Integer id);
	
	void deleteClassesById(Integer id);
	
	Teacher findTeacherById(Integer id);
	
	void deleteTeacherById(Integer id);
	
	List<Student> findStudentByClassId(Integer id);
	
	Classes findClassesByIdJoinFetch(Integer id);
	
	void updateClasses(Classes classes);
	
	Student findStudentById(Integer id);
	
	void updateStudent(Student student);
	
	void deleteStudentById(Integer id);
	
	void saveStudentWithGrade(Student student);
	
	Student findStudentAndGradeByStudentId(Integer id);
	
	void saveStudent(Student student);
	
	void saveCourse(Course course);
	
	Student findStudentAndCourseByStudentId(Integer id);
	
	Course findCourseAndStudentByCourseId(Integer id);

	void update(Course course);
	
	void deleteCourseById(Integer id);
	
}
