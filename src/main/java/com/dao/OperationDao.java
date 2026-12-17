package com.dao;
/*
 * SET LINESIZE 150
SET PAGESIZE 50

COLUMN ID FORMAT 999
COLUMN QUALIFICATION FORMAT A20
COLUMN STUDENT_NAME FORMAT A25

SELECT ID, QUALIFICATION, STUDENT_NAME
FROM STUDENT;
 */
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.connection.ConnectionProvider;
import com.entity.Student;
/*
 *  update and delete 
 *   
 *  
 */
public class OperationDao {

	public static String insertData(List<Student> data) {
		Session session = ConnectionProvider
				.getConnection().openSession();
		Transaction transaction = session.beginTransaction();

		for (Student value : data) {
			session.persist(value);
		}
		transaction.commit();
		session.close();

		return "data inserted";
	}

	public static List<Student> getData(List<Student> data) {
		Session session = ConnectionProvider
				.getConnection().openSession();
		Transaction transaction = session.beginTransaction();
         List<Student> result=new ArrayList<Student>();
		for (Student value : data) {
                result.add(session
                		.get(Student.class, value.getId()));
		}
	
		transaction.commit();
		session.close();
		return result;
		

	}
	
	/* 
	 *     Student 
	 *       |- id
	 *       |- name
	 *       |- degree
	 *           may be same type 
	 *           or could be diff ?
	 *       |- if i want to update 
	 *          if have to reach to the 
	 *          database 
	 *           |- carry 
	 *           |- match
	 *           
	 *      
	 */
	
	@SuppressWarnings("removal")
	public static Student updateData
	                   (int id,String field,Object ob) {
		  
		    Session session=ConnectionProvider
		    		          .getConnection()
		    		          .openSession();
		    
		    Transaction transaction=session.beginTransaction();
		    
		         Student student = session.get(Student.class, id);
		         
		         if(field.equalsIgnoreCase("name")
		        		  && ob instanceof String) {
		        	  
		        	   String data=(String)ob;
		        	   student.setName(data);
		         }
		         if(field.equalsIgnoreCase("degree")
		        		  && ob instanceof String) {
		        	 
		        	   String data=(String)ob;
		        	   student.setDegree(data);
		        	  
		         }
		         
		         transaction.commit();
		         session.close();
		         return student;
		         
		   
	  }
	
	public static void deleteData(int id) {
		  Session session=ConnectionProvider
		          .getConnection()
		          .openSession();

Transaction transaction=session.beginTransaction();
Student student = session.get(Student.class, id);

      session.remove(student);
      System.out.println("\u001B[32m"+"Data Removed"+"\u001B[0m");
      transaction.commit();
      session.close();
  
	}

	
}






