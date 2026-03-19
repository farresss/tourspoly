package tourspoly;

import java.util.ArrayList;
import java.util.List;

public class Fortune extends Case {

	private List<CardFortune> paquet_de_carte;// le paque de carte fortune 
	
	public Fortune() {
		super();
		this.paquet_de_carte = new ArrayList<CardFortune>();
	}
	
	public void afficher() {
		if(paquet_de_carte.size() == 0) {
			System.out.println("ya rien zebi");
		}
		else {
		for(CardFortune c : paquet_de_carte ) {
			System.out.println(c.toString());
		}
		}
	}
	
	public Fortune(List<CardFortune> paquet_de_carte) {
		this.paquet_de_carte = paquet_de_carte;
	}

	public List<CardFortune> getPaquet_de_carte() {
		return paquet_de_carte;
	}

	public void setPaquet_de_carte(List<CardFortune> paquet_de_carte) {
		this.paquet_de_carte = paquet_de_carte;
	}
	
	
}
