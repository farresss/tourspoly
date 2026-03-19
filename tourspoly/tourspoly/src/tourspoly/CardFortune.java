package tourspoly;

public class CardFortune extends CardChance {// les cartes qui permettent de deplacer les joueurs aussi une classe fille de carte 
	public CardFortune(String texte , int valeurs,long id ) {// constructor 
		super(texte,valeurs,id);
		// TODO Auto-generated constructor stub
	}
	/*
	@Override
	public String toString() {
		return "FortuneCard [ = " + getTexte() + ", la valeur ="
			
				+ getValue() + ", l'id et pas uen idée =" + getId() + "]";
	}*/
	
	public String toString() {
		return "FortuneCard [ = "+ super.toString();
	}

}
