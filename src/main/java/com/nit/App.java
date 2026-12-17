package com.nit;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.connection.ConnectionProvider;
import com.dao.OperationDao;
import com.entity.Student;

import lombok.val;

/**
 * Hello world!
 *
 */
public class App {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		List<Student> data = new ArrayList<Student>();
		while(true) {
		System.out.println("press 1 for insert ");
		System.out.println("Press 2 for fecth");
		System.out.println("Press 3 for exit");
		System.out.println("Press 4 for update");
		System.out.println("Press 5 for remove");

		int choice = sc.nextInt();
		
		
		switch (choice) {
		
		case 1:
			

			Student student = null;
			System.out.println("Enter how many student you want to add");
			int choice1 = sc.nextInt();

			for (int i = 1; i <= choice1; i++) {
				System.out.println("Enter the student name");
				String name = sc.next();
				System.out.println("Enter the student degree");
				String degree = sc.next();

				student = new Student();//

				student.setName(name);
				student.setDegree(degree);

				boolean b = data.add(student);

			}
			
			 String insertData = OperationDao.insertData(data);
			 System.out.println("Status :"+insertData);
			 
			break;
		case 2:
			     System.out.println(OperationDao.getData(data).size());    
			  OperationDao.getData(data)
			            .forEach(System.out::println);
			       
			break;
		case 3:
			System.out.println("Thanks for using this app!");
			System.exit(0);
			break;
		case 4:
			   System.out.println("Enter name for updating the name");
			   System.out.println("Enter degree for updating the degree");
			   String updateChoice=sc.next();
			   
			    if(updateChoice.equalsIgnoreCase("name")) {
			    	 
			    	 System.out.println("Enter the id of update");
			    	 int updateId=sc.nextInt();
			    	 System.out.println("Enter the name of update");
			    	 String updateName=sc.next();
			    	 
			    	  for(Student value:data) {
			    		   if(value.getId()==updateId) {
			    			    Student updateData = OperationDao.updateData
			    			    (updateId, updateChoice, updateName);
			    			    System.out.println("\u001B[31m"+"Data ( NAME ) Updated"+"\u001B[0m");
			    			    System.out.println(updateData);
			    		   }
			    		   else {
			    			    System.out.println("Id not matched!");
			    		   }
			    	  }
			    }
			    else if(updateChoice.equalsIgnoreCase("degree")) {
			    	System.out.println("Enter the id of update");
			    	 int updateId=sc.nextInt();
			    	 System.out.println("Enter the degree of update");
			    	 String updatedegree=sc.next();
			    	 
			    	  for(Student value:data) {
			    		   if(value.getId()==updateId) {
			    			    Student updateData = OperationDao.updateData
			    			    (updateId, updateChoice, updatedegree);
			    			    System.out.println("\u001B[31m"+"Data (Degree) Updated"+"\u001B[0m");
			    			    System.out.println(updateData);
			    			    break;
			    		   }
			    		   else {
			    			    System.out.println("Id not matched!");
			    		   }
			    	  }
			    }
			   
			break;
		case 5:
			     System.out.println("Enter the id for remove");
			      int idForRemove=sc.nextInt();
			      
			        for(Student value:data) {
			        	 if(value.getId()==idForRemove) {
			        		  OperationDao.deleteData(idForRemove);
			        		  break;
			        	 }
			        	 else {
			        		  System.out.println("id NOT FOUND");
			        	 }
			        }
			 break;
		default:
			break;

		}
		}

	}
}
