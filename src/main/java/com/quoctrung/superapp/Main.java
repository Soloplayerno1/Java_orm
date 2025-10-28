package com.quoctrung.superapp;

import com.quoctrung.superapp.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        insertStudent();
        getAllStudents();
    }

    // INSERT (CREATE NEW STUDENT)
    public static void insertStudent(){

        // Send server configuration for JPA: (provider: HIBERNATE), database server(mysql)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "com.quoctrung.superapp-PU"
        ); // This class for connecting database

        // This class for interacting with database
        EntityManager em = emf.createEntityManager();
        Student trung = new Student("DQT2706", "Trung Đào", 2006, 9.0);

        em.getTransaction().begin();
        em.persist(trung);
        em.getTransaction().commit();

        /* Transaction:
        * ensure data is transfered success, without success it will roll back
        * */
        em.close();
        emf.close();
    }

    // SELECT * (GET ALL DATA)
    public static void getAllStudents(){
        // Send server configuration for JPA: (provider: HIBERNATE), database server(mysql)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory(
                "com.quoctrung.superapp-PU"
        ); // This class for connecting database

        // This class for interacting with database
        EntityManager em = emf.createEntityManager();
        List<Student> students = em.createQuery("FROM Student", Student.class).getResultList();
        for(Student student : students){
            System.out.println(student);
        }

        em.close();
        emf.close();
    }
}