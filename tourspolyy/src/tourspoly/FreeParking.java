package tourspoly;

public class FreeParking extends Case{
	private long id ;
	private int montant  ; // la case recupere le montant de chacun 
	
	public FreeParking(){
		this.montant = 0;
	}
	
	public void resetMontant() {// si un joueur tombe sur la case il reset le pris et recuper tout 
		this.montant = 0;
	}
	
	public int getMontant() {
		return montant;
	}
	
	public void setMontant(int montant) {
		this.montant += montant;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}
}
