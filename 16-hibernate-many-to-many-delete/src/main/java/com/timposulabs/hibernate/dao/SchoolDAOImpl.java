package com.timposulabs.hibernate.dao;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.timposulabs.hibernate.entity.Classes;
import com.timposulabs.hibernate.entity.Course;
import com.timposulabs.hibernate.entity.Student;
import com.timposulabs.hibernate.entity.Teacher;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

@Repository
public class SchoolDAOImpl implements SchoolDAO {

	private EntityManager entityManager;
	
	public SchoolDAOImpl(EntityManager entityManager) {
		this.entityManager = entityManager;
	}

	@Override
	@Transactional
	public void saveClasses(Classes classes) {
		entityManager.persist(classes);		
	}
	
	@Override
	@Transactional(readOnly = true)
	public Classes findClassById(Integer id) {
		return entityManager.find(Classes.class, id);
	}
	
	@Override
	@Transactional
	public void deleteClassesById(Integer id) {
		Classes classes = entityManager.find(Classes.class, id);
		List<Student> students = classes.getStudents();
		
		// menghapus semua referensi Classes dalam data Student sebelum dihapus
		for (Student student : students) {
			student.setClasses(null);
		}
		
		// remove the associated object reference and break bi-directional link
		classes.getTeacher().setClasses(null);
				
		entityManager.remove(classes);	
	}

	@Override
	@Transactional(readOnly = true)
	public Teacher findTeacherById(Integer id) {
		return entityManager.find(Teacher.class, id);
	}
	
	@Override
	@Transactional
	public void deleteTeacherById(Integer id) {
		entityManager.remove(entityManager.find(Teacher.class, id));
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<Student> findStudentByClassId(Integer id) {
		TypedQuery<Student> query = entityManager.createQuery(
					"FROM Student where classes.id = :data", Student.class);
		query.setParameter("data", id);
		
		List<Student> student = query.getResultList();
		
		return student;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Classes findClassesByIdJoinFetch(Integer id) {
		TypedQuery<Classes> query = entityManager.createQuery(
				"SELECT c FROM Classes c "
				+ "JOIN FETCH c.students "
				+ "JOIN FETCH c.teacher " // multiple join fetch
				+ "WHERE c.id = :data", Classes.class);
		query.setParameter("data", id);
		
		Classes kelas = query.getSingleResult();
		
		return kelas;
	}
	
	@Override
	@Transactional
	public void updateClasses(Classes classes) {
		entityManager.merge(classes);	
	}
	
	@Override
	@Transactional(readOnly = true)
	public Student findStudentById(Integer id) {
		return entityManager.find(Student.class, id);
	}
	
	@Override
	@Transactional
	public void updateStudent(Student student) {
		entityManager.merge(student);
	}
	
	@Override
	@Transactional
	public void deleteStudentById(Integer id) {
		entityManager.remove(entityManager.find(Student.class, id));	
	}
	
	@Override
	@Transactional
	public void saveStudentWithGrade(Student student) {
		entityManager.merge(student);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Student findStudentAndGradeByStudentId(Integer id) {
		TypedQuery<Student> query = entityManager.createQuery(
				"SELECT s FROM Student s "
				+ "JOIN FETCH s.grades "
				+ "WHERE s.id = :data", Student.class);
		query.setParameter("data", id);
		
		Student student = query.getSingleResult();
		return student;
	}
	
	@Override
	@Transactional
	public void saveStudent(Student student) {
		entityManager.persist(student);
	}
	
	@Override
	@Transactional
	public void saveCourse(Course course) {
		entityManager.persist(course);
	}
	
	@Override
	@Transactional(readOnly = true)
	public Student findStudentAndCourseByStudentId(Integer id) {
		TypedQuery<Student> query = entityManager.createQuery(
				"SELECT s FROM Student s "
				+ "JOIN FETCH s.courses "
				+ "WHERE s.id = :id", Student.class);
		query.setParameter("id", id);
		
		Student student = query.getSingleResult();
		
		return student;
	}
	
	@Override
	@Transactional(readOnly = true)
	public Course findCourseAndStudentByCourseId(Integer id) {
		TypedQuery<Course> query = entityManager.createQuery(
				"SELECT c FROM Course c "
				+ "JOIN FETCH c.students "
				+ "WHERE c.id = :id", Course.class);
		query.setParameter("id", id);
		
		Course course = query.getSingleResult();
		
		return course;
	}
	
	@Override
	@Transactional
	public void update(Course course) {
		entityManager.merge(course);		
	}
	
	@Override
	@Transactional
	public void deleteCourseById(Integer id) {
		Course course = entityManager.find(Course.class, id);
		
		if (course != null) {
			// get a student
			Set<Student> students = course.getStudents();
			
			// break association
			for (Student student : students) {
				student.getCourses().remove(course);
			}
		
			entityManager.remove(course);
		}
	}
}
