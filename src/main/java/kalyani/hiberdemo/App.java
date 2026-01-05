 package kalyani.hiberdemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {

        System.out.println("APPLICATION STARTED");

        // Step 1: Hibernate Configuration
        Configuration cfg = new Configuration()
                .configure("hibernate.cfg.xml")   // make sure this file is in src/main/resources
                .addAnnotatedClass(Employee.class);

        // Step 2: Build SessionFactory
        SessionFactory sf = cfg.buildSessionFactory();

        // Step 3: Open Session
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        try {
            // Step 4: Insert a sample employee
            Employee emp = new Employee();
            emp.setName("Shruthi");
            emp.setDept("CSE");

            // Persist employee (auto-generates ID)
            session.persist(emp);
            tx.commit(); // commit the insert

            System.out.println("Employee inserted: " + emp);

            // Step 5: Fetch the employee we just inserted
            session = sf.openSession();
            Employee fetched = session.find(Employee.class, emp.getId());

            if (fetched != null) {
                System.out.println("Employee fetched: " + fetched);
            } else {
                System.out.println("Employee not found.");
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            tx.rollback();
        } finally {
            session.close();
            sf.close();
        }

        System.out.println("APPLICATION ENDED");
    }
}
