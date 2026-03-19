package tourspoly;

public class CardChance {
	private String texte;// le texte de la carte ex : "votre voiture est cassé payé" + value + "d'argent " a voir vu que tout est aleatoir 
	private int value ; // la valeur du bonus ou du malus elle sera positive si cela est positif et negative si cela est negatif 
	private long id;
		
	
	@Override
	public String toString() {
		return "[texte=" + texte + ", value=" + value + ", id=" + id + "]";
	}



	public CardChance(String texte,int value,long id) {// le but et de recuper la carechance qui est dans la base de donne 		
		this.texte = texte;
		this.value = value;
		this.id = id;
		
	}

	

	public String getTexte() {
		return texte;
	}
	public void setTexte(String texte) {
		this.texte = texte;
	}
	public int getValue() {
		return value;
	}
	public void setValue(int value) {
		this.value = value;
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	
}

