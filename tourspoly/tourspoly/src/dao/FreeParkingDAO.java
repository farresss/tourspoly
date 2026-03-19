package dao;

import java.sql.*;
import java.util.ArrayList;

import tourspoly.FreeParking;

public class FreeParkingDAO extends DAO<FreeParking> {

	@Override
	public ArrayList<FreeParking> read() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public FreeParking create(FreeParking fp) {
		String requete = "INSERT INTO case_park_gratuit (montant) VALUES (?)";
        try {
            PreparedStatement ps = connect.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, fp.getMontant());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                fp.setId(rs.getLong(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return fp;
	}

	@Override
	public void update(FreeParking fp) {
		String requete = "UPDATE joueur SET montant = ? WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setInt(1, fp.getMontant());
            ps.setLong(4,fp.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
  
	}

	@Override
	public void delete(FreeParking obj) {// pas besoin 
		// TODO Auto-generated method stub
		
	}
	

}