package org.Vinay;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


//import java.lang.module.Configuration;

public class Main {
    public static void main(String[] args) {

        Student student=new Student(); //Created an object by using the class Student

        //To fetch the data in the output console we don't need the objects, because the data was already been saved in the database. Now we want to get the data from the postgresql database.
        student.setId(6); //setting the values by using Student class variables.
        student.setName("Venkateshwarlu");
        student.setMarks(94);

        //Now hibernate has to save with student object below are proceedings

//        Configuration config= new Configuration(); //here we need to configure to create the object
//        config.addAnnotatedClass(org.Vinay.Student.class);
//        config.configure(); //Here it will load the file hibernate.cfg.xml default or you can pass in the closed brackets.

        //We can write the above three lines of code into one line as shown in below:
        SessionFactory factory = new Configuration()
                .addAnnotatedClass(org.Vinay.Student.class)
                .configure()
                .buildSessionFactory(); //And we have to open the factory to store the object

        Session session=factory.openSession(); //here we have to build the session to show the object

        Transaction transaction=session.beginTransaction();

//        student = session.find(Student.class, 2); //This is the command line to fetch the data from the Student class.
//        System.out.println(student);

        session.persist(student); //here use PERSIST if you want to CREATE and SAVE the data
        //session.merge(student); //Here use MERGE if you want to UPDATE the data. Here we are updating the existing data.for that we need objects. This merge will update the data or it will create a data if that data is not available.

        transaction.commit();

        session.close(); //Here we need to close the resources.
        factory.close();



    }
}