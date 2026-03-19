package tourspoly;



public class TrainStation extends Case{
	private long id ; 
	private String nom_gare;// nom de la rue 
	private Player jappartient;// le joueur a qui appartient la rue 
	private int prix_achat;// le prix de la rue 
	private int loyer;// le loyer de la rue
	//private int hypoteque; // prix de l'hypoteque 
	
	public TrainStation(String nom_gare,int loyer,int prix_achat,long id ){// constructor
		super();
		this.nom_gare = nom_gare;
		this.loyer = loyer;
		this.prix_achat = prix_achat;
		//this.setHypoteque(hypoteque);
		this.jappartient = null ;
		this.id = id ;
	}
	public TrainStation(String nom_gare,int loyer,int prix_achat){// constructor
		super();
		this.nom_gare = nom_gare;
		this.loyer = loyer;
		this.prix_achat = prix_achat;
		//this.setHypoteque(hypoteque);
		this.jappartient = null ;

	}
	
	
	@Override
	public String toString() {
		return "TrainStation [id=" + id + ", nom_gare=" + nom_gare + ", jappartient=" + jappartient + ", prix_achat="
				+ prix_achat + ", loyer=" + loyer + "]";
	}

	public void setLoyer(int loyer) {
		this.loyer = loyer;
	}

	public Player getJappartient() {
		return jappartient;
	}
	
	public void setJappartient(Player jappartient) {
		this.jappartient = jappartient;
	}
	
	public int getPrix_achat() {
		return prix_achat;
	}
	
	public int getLoyer() {
		return loyer;
	}
	
	public boolean pasAcheter() {
		return jappartient == null;
	}

	public String getNom_gare() {
		return nom_gare;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
/*
	public int getHypoteque() {
		return hypoteque;
	}

	public void setHypoteque(int hypoteque) {
		this.hypoteque = hypoteque;
	}	*/
}
