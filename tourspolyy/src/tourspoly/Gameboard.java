package tourspoly;

import java.awt.Color;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.CardChanceDAO;
import dao.CardFortuneDAO;
import dao.StreetDAO;
import dao.TrainStationDAO;

public class Gameboard {
	private List<Case> plt;
	private int taille_p;
	
	private Map<Color,Integer> nb_color;
	

	public Gameboard(int x) {
		
		/* init tab gare */
		TrainStationDAO tsdao = new TrainStationDAO();
		ArrayList<TrainStation> lts= tsdao.read();
		List<TrainStation> lqs = new ArrayList<TrainStation>();    
		for(int i = 0; i < 4 ; i++) {
		    	int n = lts.size();
		        int a = (int) (Math.random() * n);
		        lqs.add(lts.get(a));
		        lts.remove(a);
		}
	    TrainStation[] ts = to_tab(lqs, TrainStation.class);
		
	    /* init street */
	    StreetDAO stdo = new StreetDAO();
		Street[] rues = to_tab(stdo.read(), Street.class);
	    
		taille_p = x;
		int n = taille_p / 4;
		plt = new ArrayList<Case>();
		this.nb_color = new HashMap<Color, Integer>();
		
		int cpt_ts = 0; //nb_gare dans la ligne
		int cpt_chance = 0; //nb_chance dans la ligne
		int cpt_fortune = 0; //nb_fortune dans la ligne/
		int cpt_street = 0; //nb_rue dans la ligne/
		boolean choice = false;
		int z;
		int j = 0;
		int ts_i = 0;
		
		
		for(int i = 0; i < this.taille_p; i++) {
			if(i == 0) {
				plt.add(new StartCase());
			}else if( i == n){
				plt.add(new Jail());
				cpt_ts = 0; 
				cpt_chance = 0; 
				cpt_fortune = 0; 
				cpt_street = 0;
			}else if( i == n * 2){
				plt.add(new FreeParking());
				cpt_ts = 0; 
				cpt_chance = 0; 
				cpt_fortune = 0; 
				cpt_street = 0;
			}else if( i == n * 3){
				plt.add(new GoToJail());
				cpt_ts = 0; 
				cpt_chance = 0; 
				cpt_fortune = 0; 
				cpt_street = 0;
			}
			else {
				choice = false;
				while (!choice) {
					z = (int) (Math.random() * 4) + 1;
					if (z == 1 && cpt_street < 6) {
						plt.add(rues[j]);
						nb_color.merge(rues[j].getColor(), 1, Integer::sum); // ajoute 1 grace // sum si color existe deja
						cpt_street++;
						choice = true;
						j++;
					}
					else if ( z == 2 && cpt_ts < 1 && cpt_street > 1) {
						plt.add(ts[ts_i]);
						ts_i++;
						cpt_ts++;
						choice = true;
					}
					else if (z == 3 && cpt_chance < 1 && cpt_street > 1) {
						Chance ch = new Chance();
						CardChanceDAO cc = new CardChanceDAO();
						ch.setPaquet_de_carte( cc.read());
						plt.add(ch);
						cpt_chance++;
						choice = true;
					}
					else if (z == 4 && cpt_fortune < 1 && cpt_street > 3) {
						Fortune f = new Fortune();
						CardFortuneDAO cf = new CardFortuneDAO();
						f.setPaquet_de_carte( cf.read());
						plt.add(f);
						cpt_fortune++;
						choice = true;
					}
				}
			}
		}
	}
	

	public void posJoueur() {
		int i = 0;
		while(i < this.taille_p) {
			System.out.println(this.plt.get(i).toString());
			i++;
		}
	}
	
	public int getTaille_p() {
		return taille_p;
	}
	
	public List<Case> getPlt() {
		return plt;
	}


	public Map<Color, Integer> getNb_color() {
		return nb_color;
	}
	
	
	public <T> T[] to_tab(List<T> l, Class<T> clazz) {
        // Crée un tableau générique en utilisant Array.newInstance
        T[] tab = (T[]) Array.newInstance(clazz, l.size());

        for (int i = 0; i < l.size(); i++) {
            tab[i] = l.get(i); // Copie les éléments de la liste dans le tableau
        }

        return tab; // Retourne le tableau
    }

    
}
