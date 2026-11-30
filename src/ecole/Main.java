package ecole;

public class Main {
	   public static void main(String[] args) {

	        // 2 étudiants
	        Etudiant e1 = new Etudiant("Ben Ali", "Sami", "sami@mail.tn", "E001");
	        e1.ajouterNote(14);
	        e1.ajouterNote(16);

	        Etudiant e2 = new Etudiant("Trabelsi", "Amira", "amira@mail.tn", "E002");
	        e2.ajouterNote(12);
	        e2.ajouterNote(11);

	        // 2 enseignants
	        Enseignant p1 = new Enseignant("Gharbi", "Mounir", "mounir@mail.tn", "Java", 20);
	        Enseignant p2 = new Enseignant("Jlassi", "Leila", "leila@mail.tn", "Bases de données", 18);

	        // Tableau polymorphe
	        Personne[] personnes = { e1, e2, p1, p2 };

	        // Parcours et affichage
	        for (Personne p : personnes) {
	            p.afficherInfos();
	            System.out.println("");
	        }
	        // Bonus : 
	        Cours java = new Cours("Programmation Java", p1);
	        java.inscrire(e1);
	        java.inscrire(e2);
	        java.afficherMeilleurEtudiant();
	    }
	}

