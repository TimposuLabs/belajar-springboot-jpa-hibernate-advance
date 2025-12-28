package com.timposulabs.hibernate.dao;

import com.timposulabs.hibernate.entity.Classes;

public interface SchoolDAO {

	void saveClasses(Classes classes);
	
	Classes findClassById(Integer id);
	
	void updateClasses(Classes classes);
	
	void deleteClassesById(Integer id);
}
