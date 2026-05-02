package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Scanner sc = new Scanner(System.in);

        // -------- INSERT OPERATION --------
        session.beginTransaction();

        Project p = new Project();
        p.setName("Hibernate Project");
        p.setDescription("End Exam Demo");
        p.setDate(new Date());
        p.setStatus("Completed");

        int id = (int) session.save(p);
        session.getTransaction().commit();

        System.out.println("Project Inserted with ID: " + id);

        // -------- FETCH BY ID --------
        System.out.print("Enter Project ID to View: ");
        int pid = sc.nextInt();

        Project proj = session.get(Project.class, pid);

        if(proj != null)
        {
            System.out.println("ID: " + proj.getId());
            System.out.println("Name: " + proj.getName());
            System.out.println("Description: " + proj.getDescription());
            System.out.println("Date: " + proj.getDate());
            System.out.println("Status: " + proj.getStatus());
        }
        else
        {
            System.out.println("Project Not Found");
        }

        session.close();
        sf.close();
        sc.close();
    }
}