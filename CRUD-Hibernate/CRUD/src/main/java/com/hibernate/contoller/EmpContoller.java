package com.hibernate.contoller;

import java.util.Scanner;

import com.hibernate.dao.EmpDao;

public class EmpContoller {
	private static EmpDao dao=new EmpDao();

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		boolean op = true;
		while (op) {
			System.out.println(
					"Options \n 1)Insert the Data \n 2)Update The Data \n 3)Fetch The Data \n 4)Fetch By Id \n 5) Delete the data \n 6) fetchby Email \n 7)update salrayby email \n 8)countofsecondMax salary \n 9)fetch bystart letter \n 10) Exit.. \n please enter your choice:)");
			int ch = sc.nextInt();
			switch (ch) {
			case 1: {
				 dao.insert();
			}
				break;
			case 2: {
				 dao.update();

			}
				break;
			case 3: {
				 dao.fetchById();

			}
				break;
			case 4: {
				 dao.fetchById();

			}
				break;
			case 5: {
				 dao.delete();

			}
				break;
			case 6: {
				dao.fetchbyEmail();
			}
				break;
			case 7: {
				dao.updateSalary();
			}
				break;
			case 8: {
				dao.countOfSecondMax();
			}
				break;
			case 9: {
				dao.fetchbyNameStart();
			}
				break;
			case 10: {
				op=!op;
                System.out.println("thank you..");
			}
				break;
			default:{
	        	   System.out.println("Invaild Choice........");
	           }
			}
           
		}

	}
}
