package nintendo.model;

import java.time.LocalDate;

public class Console {

	private String nom;
	private double prix;
	private LocalDate release;

	public Console(String nom, double prix, LocalDate release) {
		super();
		this.nom = nom;
		this.prix = prix;
		this.release = release;
	}
	
	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public LocalDate getRelease() {
		return release;
	}

	public void setRelease(LocalDate release) {
		this.release = release;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	@Override
	public String toString() {
		return "Console [nom=" + nom + ", prix=" + prix + ", release=" + release + "]";
	}

}
