package tourspoly;

import java.util.ArrayList;
import java.util.List;

public class Case {
	static int id_c = 0;
	
	private int i_case; 
	private List<Player> l_joueur;
	
	private int pos_x_start;
	private int pos_x_end;
	private int pos_y_start;
	private int pos_y_end;
	
	
	public Case() {
		this.i_case = id_c;
		id_c++;
		l_joueur = new ArrayList<Player>();
	}
	
	public String toString() {
		String c = "";
		int i = 0;
		while(i < l_joueur.size()) {
			c += l_joueur.get(i).getId_j() + " ";
			i++;
		}
		return c;
	}
	
	public List<Player> getL_joueur() {
		return l_joueur;
	}

	public int getI_case() {
		return i_case;
	}

	public int getPos_x_start() {
		return pos_x_start;
	}

	public void setPos_x_start(int pos_x_start) {
		this.pos_x_start = pos_x_start;
	}

	public int getPos_x_end() {
		return pos_x_end;
	}

	public void setPos_x_end(int pos_x_end) {
		this.pos_x_end = pos_x_end;
	}

	public int getPos_y_start() {
		return pos_y_start;
	}

	public void setPos_y_start(int pos_y_start) {
		this.pos_y_start = pos_y_start;
	}

	public int getPos_y_end() {
		return pos_y_end;
	}

	public void setPos_y_end(int pos_y_end) {
		this.pos_y_end = pos_y_end;
	}

	
}
