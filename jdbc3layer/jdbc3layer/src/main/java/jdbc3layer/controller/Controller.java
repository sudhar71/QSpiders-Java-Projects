package jdbc3layer.controller;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import jdbc3layer.dao.Dao;
import jdbc3layer.entity.Restorant;

public class Controller {
	public static void main(String[] args) throws SQLException {
    boolean run=true;
	do {
	Dao d=new Dao();
	Scanner sc=new Scanner(System.in);
	System.out.println("\n Enter 1 to Insert Data: \n Enter 2 to Fetch all Data \n Enter 3 to Fetch the Data \n Enter 4 to Update Data \n Enter 5 to Delete Data \n Enter 6 to oExit APP");
	System.out.println("\n Enter UR Choice:");
	int choice=sc.nextInt();
	switch(choice) {
	case 1:
		System.out.println("Enter Your Id:");
		int id=sc.nextInt();
		System.out.println("Enter Your Name:");
		sc.nextLine();
		String name=sc.nextLine();
		System.out.println("Enter Your Location:");
		String loc=sc.nextLine();
		System.out.println("Enter Your Food item:");
		String FoodItem=sc.nextLine();
		System.out.println("Enter Your Ratings:");
		String rating=sc.nextLine();
		System.out.println("Enter Your Description:");
		String desc=sc.nextLine();
		
		Restorant r=new Restorant();
		r.setId(id);
		r.setName(name);
		r.setLoc(loc);
		r.setFooditems(FoodItem);
		r.setRating(rating);
		r.setDescription(desc);
		
		int i=d.insertData(r);
		if(i>0) 
			System.out.println("Inserted");
		else
			System.out.println("not inserted");
		
		break;
	
	case 2:
		try {
	        ResultSet rs = d.fetchAll();

	        System.out.printf(
	        	    "%-5s %-15s %-12s %-35s %-10s %-15s%n",
	        	    "Id", "Name", "Location", "Food_items", "Ratings", "Description"
	        	);
	        	System.out.println("---------------------------------------------------------------------------------------------");

	        	if (rs.next()) {
		            System.out.printf(
		                "%-5s %-15s %-12s %-35s %-10s %-15s%n",
		                rs.getInt("id"),
		                rs.getString("name"),
		                rs.getString("loc"),
		                rs.getString("fooditems"),
		                rs.getString("rating"),
		                rs.getString("description")
		            );
		        } else {
		            System.out.println("No Record Found ");
		        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		break;
	
	case 3:
	    try {
	        System.out.println("Enter ID to Fetch:");
	        long fid = sc.nextLong();

	        ResultSet rs = d.fetchById(fid);

	        System.out.printf(
	            "%-5s %-15s %-12s %-35s %-10s %-15s%n",
	            "Id", "Name", "Location", "Food_items", "Ratings", "Description"
	        );
	        System.out.println("---------------------------------------------------------------------------------------------------");

	        if (rs.next()) {
	            System.out.printf(
	                "%-5s %-15s %-12s %-35s %-10s %-15s%n",
	                rs.getInt("id"),
	                rs.getString("name"),
	                rs.getString("loc"),
	                rs.getString("fooditems"),
	                rs.getString("rating"),
	                rs.getString("description")
	            );
	        } else {
	            System.out.println("No Record Found for given ID");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    break;
	
	case 4:
		System.out.println("Enter ID to Update Rating:");
	    long uid = sc.nextLong();
	    sc.nextLine();

	    System.out.println("Enter New Rating:");
	    String newRating = sc.nextLine();

	    int u = d.updateRating(uid, newRating);
	    if (u > 0)
	        System.out.println("Updated Successfully");
	    else
	        System.out.println("Update Failed");
		break;
	
	case 5:
		System.out.println("Enter ID to Delete:");
	    long did = sc.nextLong();
 
	    int del = d.deleteData(did);
	    if (del > 0)
	        System.out.println("Deleted Successfully");
	    else
	        System.out.println("Delete Failed");
		break;
		
	case 6:
//		 System.out.println("Exiting App...");
		 run=false;
		 break;
	default:
		System.out.println("Invalid choice");
		break;
	}
    }while(run);
	
	}
}
	
