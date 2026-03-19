package tourspoly;

public class Bank {
	private long id ;
	private int solde;
	
	public Bank() {
		this.solde = 1500; // la somme de depart par defaut 
	}
	
	public int getSolde() {
		return this.solde;
	}
	
	public void setSolde(int montant) {
		this.solde += montant;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}



	
		
}

