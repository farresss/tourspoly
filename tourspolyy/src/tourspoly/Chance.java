package tourspoly;

import java.util.ArrayList;
import java.util.List;

public class Chance extends Case{

	private List<CardChance> paquet_de_carte ;// liste du paquet de carte chance 
	public Chance() {
		super();
		this.paquet_de_carte = new ArrayList<CardChance>();
	}
	
	public void afficher() {
		for(CardChance c : paquet_de_carte ) {
			System.out.println(c.toString());
		}
	}
	
	public List<CardChance> getPaquet_de_carte() {// pour avoir le paquet de carte 
		return paquet_de_carte;
	}
	
	public void setPaquet_de_carte(List<CardChance> paquet_de_carte) {
		this.paquet_de_carte = paquet_de_carte;
	}
}
