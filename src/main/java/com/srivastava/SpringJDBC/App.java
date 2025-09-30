package com.srivastava.SpringJDBC;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import com.srivastava.beans.Student;
import com.srivastava.resources.AppConfig;
import com.srivastava.rowmapper.StudentRowMapper;

public class App 
{
    public static void main( String[] args )
    {
    	
      ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
       
      //here we get the bean(object) of the JDBCtemplate class which is created in the App.Config class
      JdbcTemplate myJdbcTemplate = (JdbcTemplate) context.getBean(JdbcTemplate.class);
      
      //Insert query
      
//       int roll_no = 18;
//       String name = "Kalim";
//       String className = "BBA";
//       String section = "A";
//       
//       String insertQueryString = "Insert into student values (? , ?, ?, ?)";
//       
//       int count =  myJdbcTemplate.update(insertQueryString, roll_no, name, className, section);
//        
//       if(count > 0) {
//    	   System.out.println("insertion successful");
//       }else {
//    	   System.out.println("insertion failed");
//       }
       
       //Update query
       
//      int roll_no = 43;
//      String className = "inter";
//      
//      String updatequeryString = "Update student set rollno = ? where class= ?";
//      int count =  myJdbcTemplate.update(updatequeryString, roll_no, className);
//      
//      if(count > 0) {
//    	  System.out.println("Update successfully");
//      }else {
//    	  System.out.println("Failed to update");
//      }
//      
       
       //delete query
//       int roll_no = 18;
//       String deleteQueryString = "Delete from student where rollno = ?";
//       
//       int count = myJdbcTemplate.update(deleteQueryString, roll_no);
//       if(count > 0) {
//    	   System.out.println("Deletion successful");
//       }else {
//    	   System.out.println("deletion failed");
//       }
//  
        
      //retrieve query
      
      String selectQueryString = "Select * from student";
      
      //we are passing the studentRowMapper object along with the Select query string , and store it in the List of Student Type
      
      List<Student> studentList =  myJdbcTemplate.query(selectQueryString, new StudentRowMapper() );
      
      for(Student std : studentList ) {
    	  
    	  System.out.println("name " + std.getNameString() );
    	  System.out.println("rollno "+ std.getRollno());
    	  System.out.println("class " + std.getClassString());
    	  System.out.println("section "+ std.getSectionString());
    	  System.out.println();
    	  
      }
      
    		  
    }
}
