package com.timposulabs.hibernate.dao;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.timposulabs.hibernate.entity.Classes;
import com.timposulabs.hibernate.entity.Teacher;

import jakarta.persistence.EntityManager;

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
		entityManager.remove(entityManager.find(Classes.class, id));	
	}

	@Override
	@Transactional(readOnly = true)
	public Teacher findTeacherById(Integer id) {
		return entityManager.find(Teacher.class, id);
	}
}
