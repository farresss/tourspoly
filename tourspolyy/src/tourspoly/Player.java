package tourspoly;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.ImageIcon;


public class Player {

	@Override
	public String toString() {
		return "Player [id_bd=" + id_bd + ", nom=" + nom + ", compte=" + compte + ", pos_j=" + pos_j + ", nb_gare="
				+ nb_gare + "]";
	}


	static int id = 1;
	private long id_bd;
	private int id_j;
	private String nom;
	private Bank compte;
	private int pos_j;// positon du joueur
	private List<Case> biens; 
	private Map<Color,Integer> color_nombre; // color_nombre = nombre de rue de la meme couleur que contient le joueur 
	private int nb_gare ;
	private ImageIcon pion;
	
	public Player(String n) {
		this.nom = n;
		this.pos_j = 0;
		this.biens = new ArrayList<Case>();
		this.color_nombre = new HashMap<Color, Integer>();
		this.nb_gare = 0;
	}
	
	
	public void deplacer(int v_de, Gameboard p) {
		p.getPlt().get(this.pos_j).getL_joueur().remove(this);
		int pos = (this.pos_j + v_de) % p.getTaille_p();
		if (pos < 0) {
            pos += p.getTaille_p();
        }
		this.pos_j = pos;
		p.getPlt().get(this.pos_j).getL_joueur().add(this);
	}

	public void acheter_rue(Street r) {// achete ta case 
		//if((r.pasAcheter()) && (this.compte.getSolde() > r.getPrix_achat())){  
			this.compte.setSolde(r.getPrix_achat() * -1);
			biens.add(r);
			r.setJappartient(this);
			color_nombre.merge(r.getColor(), 1, Integer::sum);  // ajoute 1 grace // sum si color existe deja
		//}
	}
	
	public void payer_loyer(Street rue) {//
		this.compte.setSolde(rue.getLoyer() * -1);
		rue.getJappartient().getCompte().setSolde(rue.getLoyer());
	}
	
	public void payer_loyer_ts(TrainStation ts) {//
		this.compte.setSolde(ts.getLoyer() * -1);
		ts.getJappartient().getCompte().setSolde(ts.getLoyer());
	}
	
	public void acheter_maison(Street rue) {// achete une amelioration 
		rue.addNb_maison();
		this.compte.setSolde(rue.getPrix_maison() * -1);
		rue.setLoyer( rue.getLoyers()[rue.getNb_maison()]);
	}

	public void acheter_hotel(Street rue ){ // 4 maison 
		rue.setNb_hotel();
		this.compte.setSolde(rue.getPrix_maison() * -1);
		rue.setLoyer( rue.getLoyers()[5]);
	}
	
	// Gares //
	public void acheter_gare(TrainStation gare) {
		this.compte.setSolde(gare.getPrix_achat() * -1);
		this.nb_gare += 1;
		gare.setJappartient(this);
		this.biens.add(gare);
	}
	
	// Prison //
	public void exitjail(Jail c) {// pour le faire sortir de prison 
		System.out.println("qsdfsq");
		this.compte.setSolde((150 + 200) * -1);// on lui retire de l'argent pour qu'il sorte 
		c.libererPrisonnier(this);
	}
	
	public boolean in_jail(Jail c) {
		return c.getPrisonnier().contains(this);
	}
	
	// parc gratuit //
	public void execute_card(CardChance c, FreeParking fp) {// goltm = give or last the money gagne ou perdre l'argent avec le bonus et le malus 
		if(c.getValue() > 0) {
			this.compte.setSolde(c.getValue());// il gagne de l'argent 
		}
		else {
			this.compte.setSolde(c.getValue());// il perd de l'argent et l'envoie dans le park gratuit 
			fp.setMontant(c.getValue());
		}
	}
	
	public void end_player() {
		for (Case bien : biens) {
			if (bien instanceof Street) {
				((Street) bien).setNb_maison(0);
				((Street) bien).setNb_hotel(0);
				((Street) bien).setJappartient(null);
			}
			
			if (bien instanceof TrainStation) {
				((TrainStation) bien).setJappartient(null);
			}
		}
	}
	
	// Getters Setters // 
	public int getId_j() {
		return id_j;
	}
	
	public void  setId_j(int id) {
		this.id_j = id ;
	}
	
	public int getPos_j() {
		return pos_j;
	}

	public String getNom() {
		return nom;
	}

	public Bank getCompte() {
		return compte;
	}
	
	public void setCompte(Bank compte) {
		this.compte = compte;
	}

	public List<Case> getBiens() {
		return biens;
	}

	public Map<Color, Integer> getColor_nombre() {
		return color_nombre;
	}

	public int getNb_gare() {
		return nb_gare;
	}
	
	public void setPos_j(int pos_j) {
		this.pos_j = pos_j;
	}

	public ImageIcon getPion() {
		return pion;
	}

	public void setPion(ImageIcon pion) {
		this.pion = pion;
	}

	public long getId_bd() {
		return id_bd;
	}

	public void setId_bd(long id_bd) {
		this.id_bd = id_bd;
	}
	
	
}

