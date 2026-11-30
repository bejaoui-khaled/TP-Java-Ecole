package ecole;

public abstract class Personne {
	  // Attributs privés
    private String nom;
    private String prenom;
    private String email;
    
    // Constructeur
    public Personne(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }
    
    // Getters
    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getEmail() {
        return email;
    }
    
    // Méthode abstraite
    public abstract String getRole();
    
    // Affichage des informations communes
    public void afficherInfos() {
        System.out.println("Rôle : " + getRole());
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Email : " + email);
    }
}

