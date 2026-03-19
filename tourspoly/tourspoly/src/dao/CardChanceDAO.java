package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import tourspoly.CardChance;

public class CardChanceDAO extends DAO<CardChance> {

	@Override
	public ArrayList<CardChance> read() {
		   ArrayList<CardChance> listdecarte = new ArrayList<>();
	        String requete = "SELECT * FROM cartechance";
	        try {
	            ResultSet rs = stmt.executeQuery(requete);
	            while (rs.next()) {
	                CardChance carte = new CardChance(rs.getString("texte"),rs.getInt("valeur"),rs.getLong("id"));// l'id est deja dans la base de donne 
	                
	                listdecarte.add(carte);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return listdecarte;
	}

	@Override
	public CardChance create(CardChance obj) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void update(CardChance obj) {
		// TODO Auto-generated method stub
	}

	@Override
	public void delete(CardChance obj) {
		// TODO Auto-generated method stub
		
	}

}