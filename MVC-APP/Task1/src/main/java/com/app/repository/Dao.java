package com.app.repository;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.app.entity.Register;
import com.app.entity.Todo;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
@Repository
public class Dao {

    private static EntityManagerFactory emf =Persistence.createEntityManagerFactory("todo");
    private static EntityManager em = emf.createEntityManager();
    private static EntityTransaction tx = em.getTransaction();

    
    public void save(Register register) {
        tx.begin();
        em.persist(register);
        tx.commit();
    }

   
    public Register findByEmailAndPassword(String email, String password) {

        try {
            return em.createQuery(
                    "SELECT r FROM Register r WHERE r.email=:email AND r.password=:password",
                    Register.class)
                    .setParameter("email", email)
                    .setParameter("password", password)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
    

    public void saveTodo(Todo todo) {
        tx.begin();
        em.persist(todo);
        tx.commit();
    }

  
    public List<Todo> getAllTodos() {
        return em.createQuery(
            "SELECT t FROM Todo t",
            Todo.class)
            .getResultList();
    }
    
    public void deleteTodo(int id) {
        tx.begin();
        Todo t = em.find(Todo.class, id);
        if (t != null) {
            em.remove(t);
        }
        tx.commit();
    }
}
