package tourspoly;

public class CardChance { // carte bounus malus argent
	
	private String texte; 
	private int value ;  
	private long id;
		
	public CardChance(String texte,int value,long id) { 	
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

