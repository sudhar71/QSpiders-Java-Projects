package com.hibernate.dao;
import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.hibernate.entity.Employee;

public class EmpDao {
	EntityManagerFactory emf;
	EntityManager em;
	EntityTransaction et;
	Scanner sc;
	{
		sc = new Scanner(System.in);
		emf = Persistence.createEntityManagerFactory("emp");
		em = emf.createEntityManager();
		et = em.getTransaction();
	}

	public void delete() {
		System.out.println("enter the emp id");
		Employee emp = em.find(Employee.class, sc.nextLong());
		et.begin();
		if (emp != null) {
			System.out.println("data deleted sucessfully...");
			em.remove(emp);
		} else {
			System.out.println("Id not FOund.......");
		}
		et.commit();
	}

	public void fetchById() {
		System.out.println("enter the emp id");
		Employee emp = em.find(Employee.class, sc.nextLong());
//		et.begin();
		if (emp != null) {
			System.out.println("Id:" + emp.getId());
			System.out.println("Name:" + emp.getName());
			System.out.println("salary:" + emp.getSalary());
			System.out.println("dept:" + emp.getDept());
			System.out.println("email:" + emp.getEmail());
		} else {
			System.out.println("Id not FOund.......");
		}
//		et.commit();	
	}

	public void update() {
		System.out.println("enter the emp id");
		Employee emp = em.find(Employee.class, sc.nextLong());
		et.begin();
		if (emp != null) {
			System.out.println("Enter the updated Name:");
			emp.setName(sc.next());
			System.out.println("Enter the updated salary:");
			emp.setSalary(sc.nextDouble());
			System.out.println("Enter the updated Dept:");
			emp.setDept(sc.next());
			System.out.println("Enter the updated email:");
			emp.setEmail(sc.next());
			em.merge(emp);
			System.out.println("updated sucessfully............");
		} else {
			System.out.println("Id not FOund.......");
		}
		et.commit();
	}

	public void insert() {
		Employee emp = new Employee();
		System.out.println("Enter the Id:");
		emp.setId(sc.nextLong());
		System.out.println("Enter the Name:");
		emp.setName(sc.next());
		System.out.println("Enter the Dept:");
		emp.setDept(sc.next());
		System.out.println("Enter the salary:");
		emp.setSalary(sc.nextDouble());
		System.out.println("Enter the  email:");
		emp.setEmail(sc.next());
		et.begin();
		em.persist(emp);
		et.commit();
	}

	public void fetchbyEmail() {
		String jpql = "select e from Employee e where e.email=?1";
		Query q = em.createQuery(jpql);
		System.out.println("Enter the  email:");
		q.setParameter(1, sc.next());
		Employee e = (Employee) q.getSingleResult();
		if (e != null) {
			System.out.println(e);
		} else {
			System.out.println("email found found");
		}
	}

	public void updateSalary() {
		String jpql = "update Employee e set e.salary=e.salary+e.salary*20/100 where e.email=?1";
		et.begin();
		Query q = em.createQuery(jpql);
		System.out.println("Enter the  email:");
		q.setParameter(1, sc.next());
		int res = q.executeUpdate();
		et.commit();
		if (res > 0) {
			System.out.println("updated sucessfully");
		} else {
			System.out.println("email found found");
		}
	}

	public void countOfSecondMax() {
		String jpql = "select count(e) from Employee e where e.salary=(select max(e2.salary) from Employee e2 where e2.salary<(select max(e3.salary) from Employee e3))";
		Query q = em.createQuery(jpql);
		Long res = (Long) q.getSingleResult();
		if (res > 0) {
			System.out.println("second max: " + res);
		} else {
			System.out.println("no one found");
		}
	}
	public void fetchbyNameStart() {
		String jpql = "select e from Employee e where e.name like ?1";
		Query q = em.createQuery(jpql);
		System.out.println("Enter the  starting letter:");
		q.setParameter(1, sc.next()+"%");
		List<Employee> e =q.getResultList();
		if (e != null) {
			System.out.println(e);
		} else {
			System.out.println("email found found");
		}
	}

}
