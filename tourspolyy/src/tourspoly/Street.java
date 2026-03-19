package tourspoly;

import java.awt.Color;

public class Street extends Case{
	private long id; 
	private String nom_rue;// nom de la rue 
	private Player jappartient;// le joueur a qui appartient la rue 
	private int prix_achat;// le prix de la rue 
	private int prix_maison;// prix d'une maison 
	private int nb_maison;// nbmaison
	private int nb_hotel; // nombre d'hotel
	private Color color;// la couleur de la maison 
	private int hypoteque; // prix de l'hypoteque 
	private int loyers[];
	private int loyer;
	
	public Street(String nom_rue, int prix, int loyers[], int prix_maison,Color color) {
		super();
		this.nb_hotel = 0 ; 
		this.nom_rue = nom_rue;
		this.jappartient = null;
		this.prix_achat = prix;
		this.loyers = loyers;
		this.loyer = loyers[0];
		this.nb_maison = 0;
		this.color = color;
		this.prix_maison = prix_maison;
	}
	
	public boolean pasAcheter() {
		return jappartient == null;
	}
	
	public void addNb_maison() {// on augment le nombre de  maison 
		this.nb_maison += 1;
	}

	public int getPrix_achat() {
		return prix_achat;
	}

	public void setPrix_achat(int prix_achat) {
		this.prix_achat = prix_achat;
	}

	public int[] getLoyers() {
		return loyers;
	}
	

	public int getLoyer() {
		return loyer;
	}

	public void setLoyer(int loyer) {
		this.loyer = loyer;
	}

	public void setJappartient(Player jappartient) {
		this.jappartient = jappartient;
	}

	public Player getJappartient() {
		return jappartient;
	}

	public int getPrix_maison() {
		return prix_maison;
	}

	public String getNom_rue() {
		return nom_rue;
	}
	
	public Color getColor() {
		return color;
	}

	public void setNb_maison(int nb_maison) {
		this.nb_maison = nb_maison;
	}

	public int getNb_maison() {
		return nb_maison;
	}

	public int getNb_hotel() {
		return nb_hotel;
	}

	public void setNb_hotel() {
		this.nb_hotel++ ;
	}

	public void setNb_hotel(int nb_hotel) {
		this.nb_hotel = nb_hotel;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
	
}
