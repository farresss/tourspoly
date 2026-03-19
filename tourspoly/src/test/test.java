package test;

import java.util.ArrayList;
import java.util.List;

import dao.BankDAO;
import dao.CardChanceDAO;
import dao.CardFortuneDAO;
import dao.PlayerDAO;
import dao.StreetDAO;
import dao.TrainStationDAO;
import tourspoly.TrainStation;
import tourspoly.Bank;
import tourspoly.Player;
import tourspoly.Street;
import tourspoly.CardChance;
import tourspoly.Chance;
import tourspoly.Fortune;

public class test {
	public static void afficher(List<Street> street) {
		for(Street c : street ) {
			int[] j = c.getLoyers();
			for(int i = 0; i<j.length; i++) {
				System.out.println("le loyer : "+ i +" est de : "+ j[i] + " de la rue :"+ c.getNom_rue());
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 /*TrainStationDAO tsdao = new TrainStationDAO();
		//TrainStation[] tss = to_tab(tsdao.init_garelts(), TrainStation.class);
		 ArrayList<TrainStation> lts= tsdao.read();
		
		 List<TrainStation> lqs = new ArrayList<TrainStation>();
		    
		 for(int i = 0; i < 4 ; i++) {
		    	int n = lts.size();
		        int x = (int) (Math.random() * n);
		        lqs.add(lts.get(x));
		        lts.remove(x);
		 }
		 
		 System.out.println(lqs.toString());
		
		 
		 /*BankDAO bank = new BankDAO();
		 PlayerDAO p = new PlayerDAO();
		 Player p1 = p.create(new Player("casablanca")) ;
		 
		 p1.setCompte(bank.create(new Bank()));
		 p.initialisation(p1);
		 TrainStation ts = tsdao.create(new TrainStation("gare de veretz ", 200, 25));
		 p1.acheter_gare(ts);
		 bank.update(p1.getCompte());
		 tsdao.update(ts);
		 p.update(p1);*/
		 

		
		/*
		CardFortuneDAO c = new CardFortuneDAO();
		Fortune ca = new Fortune();
		ca.setPaquet_de_carte(c.read());
		ca.afficher();*/
		
		
		StreetDAO stdo = new StreetDAO();
		List<Street> street = stdo.read();
		System.out.println(street.toString());
		//afficher(street);
		 
		 
		 
		 

	}
}