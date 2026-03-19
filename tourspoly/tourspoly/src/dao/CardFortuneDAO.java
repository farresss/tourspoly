package dao;

import java.sql.*;
import java.util.ArrayList;
import tourspoly.CardFortune;

public class CardFortuneDAO extends DAO<CardFortune> {

    @Override
    public ArrayList<CardFortune> read() {
        ArrayList<CardFortune> list = new ArrayList<>();
        String requete = "SELECT * FROM cartefortune";
        try {
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
            	CardFortune obj = new CardFortune(rs.getString("texte"),rs.getInt("valeur"),rs.getLong("id"));
                
                list.add(obj);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }
    
    @Override
    public CardFortune create(CardFortune obj) {// pas testé 
        String requete = "INSERT INTO cartefortune (texte, valeur) VALUES (?, ?)";
        try {
            PreparedStatement ps = connect.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);
            ps.setObject(1, obj.getTexte());
            ps.setObject(2, obj.getValue());
            
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                obj.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return obj;
    }
    
    @Override
    public void update(CardFortune obj) {
        String requete = "UPDATE cartefortune SET texte = ?, valeur = ? WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setObject(1, obj.getTexte());
            ps.setObject(2, obj.getValue());
            
            ps.setLong(3, obj.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
      
    }
    
    @Override
    public void delete(CardFortune obj) {
        String requete = "DELETE FROM cartefortune WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, obj.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}