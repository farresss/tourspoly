package dao;

import java.sql.*;
import java.util.ArrayList;

import tourspoly.Bank;


public class BankDAO extends DAO<Bank> {

    @Override
    public ArrayList<Bank> read() {
        ArrayList<Bank> banques = new ArrayList<>();
        String requete = "SELECT * FROM bank";
        try {
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                Bank banque = new Bank();
                banque.setSolde(rs.getInt("solde"));
                banques.add(banque);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return banques;
    }

    @Override
    public Bank create(Bank baq) {
        String requete = "INSERT INTO bank (solde) VALUES (?)";
        try {
            PreparedStatement ps = connect.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, baq.getSolde());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                baq.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return baq;
    }

    @Override // help me 
    public void update(Bank baq) {//joueur_id = ?
        String requete = "UPDATE bank SET solde = ?  WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setInt(1, baq.getSolde());
            ps.setLong(2, baq.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    

    @Override
    public void delete(Bank baq) {
        String requete = "DELETE FROM bank WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, baq.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
      
    }
    
}