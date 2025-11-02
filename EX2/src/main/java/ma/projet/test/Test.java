package ma.projet.test;

import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.classes.EmployeTache;
import ma.projet.util.HibernateUtil;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.time.LocalDate;

public class Test {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(HibernateUtil.class);

        EmployeService employeService = context.getBean(EmployeService.class);
        EmployeTacheService employeTacheService = context.getBean(EmployeTacheService.class);
        ProjetService projetService = context.getBean(ProjetService.class);
        TacheService tacheService = context.getBean(TacheService.class);

        // --- Employés ---
        Employe emp1 = new Employe();
        emp1.setNom("Benali");
        emp1.setPrenom("Karim");
        employeService.create(emp1);

        Employe emp2 = new Employe();
        emp2.setNom("Lahmar");
        emp2.setPrenom("Inès");
        employeService.create(emp2);

        Employe emp3 = new Employe();
        emp3.setNom("Ait Said");
        emp3.setPrenom("Youssef");
        employeService.create(emp3);

        // --- Projets ---
        Projet proj1 = new Projet();
        proj1.setNom("Plateforme E-Commerce");
        proj1.setChef(emp1);
        proj1.setDateDebut(LocalDate.of(2025, 6, 1));
        proj1.setDateFin(LocalDate.of(2025, 12, 31));
        projetService.create(proj1);

        Projet proj2 = new Projet();
        proj2.setNom("Application Mobile RH");
        proj2.setChef(emp2);
        proj2.setDateDebut(LocalDate.of(2025, 7, 15));
        proj2.setDateFin(LocalDate.of(2025, 11, 30));
        projetService.create(proj2);

        // --- Tâches ---
        Tache t1 = new Tache();
        t1.setNom("Conception de la base de données");
        t1.setProjet(proj1);
        t1.setPrix(1200f);
        t1.setDateDebut(LocalDate.of(2025, 6, 5));
        t1.setDateFin(LocalDate.of(2025, 6, 20));
        tacheService.create(t1);

        Tache t2 = new Tache();
        t2.setNom("Développement du front-end");
        t2.setProjet(proj1);
        t2.setPrix(2500f);
        t2.setDateDebut(LocalDate.of(2025, 7, 1));
        t2.setDateFin(null); // encore en cours
        tacheService.create(t2);

        Tache t3 = new Tache();
        t3.setNom("Intégration API");
        t3.setProjet(proj2);
        t3.setPrix(1800f);
        t3.setDateDebut(LocalDate.of(2025, 8, 10));
        t3.setDateFin(LocalDate.of(2025, 8, 25));
        tacheService.create(t3);

        Tache t4 = new Tache();
        t4.setNom("Tests et débogage");
        t4.setProjet(proj1);
        t4.setPrix(2200f);
        t4.setDateDebut(LocalDate.of(2025, 9, 10));
        t4.setDateFin(null);
        tacheService.create(t4);

        Tache t5 = new Tache();
        t5.setNom("Déploiement sur serveur");
        t5.setProjet(proj2);
        t5.setPrix(1000f);
        t5.setDateDebut(LocalDate.of(2025, 10, 5));
        t5.setDateFin(LocalDate.of(2025, 10, 7));
        tacheService.create(t5);

        // --- Assignation des tâches ---
        EmployeTache et1 = new EmployeTache();
        et1.setEmploye(emp1);
        et1.setTache(t1);
        employeTacheService.create(et1);

        EmployeTache et2 = new EmployeTache();
        et2.setEmploye(emp2);
        et2.setTache(t2);
        employeTacheService.create(et2);

        EmployeTache et3 = new EmployeTache();
        et3.setEmploye(emp3);
        et3.setTache(t3);
        employeTacheService.create(et3);

        EmployeTache et4 = new EmployeTache();
        et4.setEmploye(emp1);
        et4.setTache(t4);
        employeTacheService.create(et4);

        EmployeTache et5 = new EmployeTache();
        et5.setEmploye(emp2);
        et5.setTache(t5);
        employeTacheService.create(et5);

        // --- Tests des méthodes ---
        System.out.println("\n--- Tâches de l’employé Karim Benali ---");
        employeService.afficherTachesParEmploye(emp1.getId());

        System.out.println("\n--- Projets gérés par Inès Lahmar ---");
        employeService.afficherProjetsGeresParEmploye(emp2.getId());

        System.out.println("\n--- Tâches planifiées du projet 'Plateforme E-Commerce' ---");
        projetService.afficherTachesPlanifieesParProjet(proj1.getId());

        System.out.println("\n--- Tâches réalisées du projet 'Application Mobile RH' ---");
        projetService.afficherTachesRealiseesParProjet(proj2.getId());

        System.out.println("\n--- Tâches avec un prix supérieur à 1500 DH ---");
        tacheService.afficherTachesPrixSuperieurA1000();

        System.out.println("\n--- Tâches réalisées entre 2025-06-01 et 2025-10-15 ---");
        LocalDate debut = LocalDate.of(2025, 6, 1);
        LocalDate fin = LocalDate.of(2025, 10, 15);
        tacheService.afficherTachesEntreDates(debut, fin);

        context.close();
    }
}
