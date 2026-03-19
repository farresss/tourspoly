package tourspoly;

import java.util.ArrayList;
import java.util.List;

public class Jail extends Case{
	private long id ;
	private List<Player> prisonnier; // Associe un joueur a la  prison ou non 

    public Jail() {
        super();
        this.prisonnier = new ArrayList<Player>();
    }

    
    public void ajouterPrisonnier(Player j) {// on ajoute les prisonier 
        prisonnier.add(j);
    }

    public void libererPrisonnier(Player j) {// pour le liberer de prison
       this.prisonnier.remove(j);
    }

 
    public boolean estEnPrison(Player j) {  // savoir si le joueur est en prison 
        return prisonnier.contains(j);
    }


	public List<Player> getPrisonnier() {
		return prisonnier;
	}


	public long getId() {
		return id;
	}


	public void setId(long id) {
		this.id = id;
	}

}
