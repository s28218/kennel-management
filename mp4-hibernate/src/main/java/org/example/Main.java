package org.example;

import org.example.model.*;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        SessionFactory sessionFactory =
                HibernateUtil.getSessionFactory();

        Session session = sessionFactory.openSession();

        try {

            session.beginTransaction();

            if (session.createQuery("from Owner", Owner.class)
                    .list()
                    .isEmpty()) {

                Owner hubba = new Owner("Hubba", "Bubba");

                Dog pumba = new Dog("Pumba", 3);
                Dog simon = new Dog("Simon", 5);

                hubba.addDog(pumba);
                hubba.addDog(simon);

                Kennel kennel =
                        new Kennel("Big Kennel", "La Paz");

                VetClinic clinic =
                        new VetClinic(
                                "VetMedCenter",
                                "Main Street 1"
                        );

                EmergencyVetClinic emergencyClinic =
                        new EmergencyVetClinic(
                                "EmergencyVetMedCenter",
                                "Emergency Street 99",
                                5,
                                true
                        );

                session.persist(hubba);
                session.persist(kennel);
                session.persist(clinic);
                session.persist(emergencyClinic);
            }

            session.getTransaction().commit();

            System.out.println("\nOWNERS:");

            List<Owner> owners =
                    session.createQuery(
                            "from Owner",
                            Owner.class
                    ).list();

            owners.forEach(System.out::println);

            System.out.println("\nDOGS:");

            List<Dog> dogs =
                    session.createQuery(
                            "from Dog",
                            Dog.class
                    ).list();

            dogs.forEach(System.out::println);

            System.out.println("\nKENNELS:");

            List<Kennel> kennels =
                    session.createQuery(
                            "from Kennel",
                            Kennel.class
                    ).list();

            kennels.forEach(System.out::println);

            System.out.println("\nCLINICS:");

            List<VetClinic> clinics =
                    session.createQuery(
                            "from VetClinic",
                            VetClinic.class
                    ).list();

            clinics.forEach(System.out::println);

        } catch (Exception e) {

            if (session.getTransaction() != null) {
                session.getTransaction().rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();
            sessionFactory.close();
        }
    }
}