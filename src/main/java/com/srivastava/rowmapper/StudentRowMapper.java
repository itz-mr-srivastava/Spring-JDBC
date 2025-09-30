package com.srivastava.rowmapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.srivastava.beans.Student;

//this class implements the RowMapper interface which is binds up with the StudentClass and overrides it mapRow method
public class StudentRowMapper implements RowMapper<Student>{
   // we set the values in the Student object and then the student object is returned from this mapRow method and then retrieved in the AppConfig class and stored in List
	
	@Override
	public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
	//this student object is created for every entry of the database	 
		Student student = new Student();
		
		student.setNameString(rs.getString("name"));
		student.setRollno(rs.getInt("rollno"));
		student.setClassString(rs.getString("class"));
		student.setSectionString(rs.getString("section"));
		
		return student;
		
		
	}
	
	

}
