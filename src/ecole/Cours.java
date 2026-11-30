
	package ecole;

	import java.util.ArrayList;

	public class Cours {

	    private String intitule;
	    private Enseignant responsable;
	    private ArrayList<Etudiant> inscrits;

	    public Cours(String intitule, Enseignant responsable) {
	        this.intitule = intitule;
	        this.responsable = responsable;
	        this.inscrits = new ArrayList<>();
	    }

	    public void inscrire(Etudiant e) {
	        inscrits.add(e);
	    }

	    public void afficherMeilleurEtudiant() {
	        if (inscrits.isEmpty()) {
	            System.out.println("Aucun étudiant inscrit");
	            return;
	        }
	        Etudiant meilleur = inscrits.get(0);
	        for (Etudiant e : inscrits) {
	            if (e.calculerMoyenne() > meilleur.calculerMoyenne()) {
	                meilleur = e;
	            }
	        }
	        System.out.println("Cours : " + intitule);
	        System.out.println("Responsable : " + responsable.getNom() + " " + responsable.getPrenom());
	        System.out.println("Meilleur étudiant : " + meilleur.getNom() + " " + meilleur.getPrenom()
	                + " (" + meilleur.calculerMoyenne() + ")");
	    }
	}