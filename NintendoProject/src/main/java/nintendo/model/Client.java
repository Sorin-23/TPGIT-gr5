package nintendo.model;

import java.util.ArrayList;
import java.util.List;

public class Client {

	String nom;
	String prenom;
	List<Achat> listeAchats;
	
	public Client(String nom, String prenom) {
		super();
		this.nom = nom;
		this.prenom = prenom;
		this.listeAchats=new ArrayList<>();
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getPrenom() {
		return prenom;
	}

	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	
	public void ajouterAchat(Achat achat) {
        listeAchats.add(achat);
    }

    public List<Achat> getListeAchats() {
        return listeAchats;
    }

	@Override
	public String toString() {
		return "Client [nom=" + nom + ", prenom=" + prenom + ", listeAchats=" + listeAchats + "]";
	}
	

}
