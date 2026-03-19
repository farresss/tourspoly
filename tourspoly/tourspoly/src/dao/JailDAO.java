package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import tourspoly.Jail;

public class JailDAO extends DAO<Jail>{

	@Override
	public ArrayList<Jail> read() {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Override
	public Jail create(Jail jl) {
		// TODO Auto-generated method stub
		 String requete = "INSERT INTO case_prison (prisonniers) VALUES (NULL)";
	        try {
	            PreparedStatement ps = connect.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);
	            ps.executeUpdate();
	            ResultSet rs = ps.getGeneratedKeys();
	            if (rs.next()) {
	                jl.setId(rs.getInt(1));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return jl;
	}

	@Override
	public void update(Jail obj) {
		String requete = "UPDATE joueur SET joueurid = ?, position = ? WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setString(1, joueur.getNom());
            ps.setDouble(2, joueur.getCompte().getSolde());
            ps.setInt(3, joueur.getPos_j());
            ps.setInt(4, joueur.getId_j());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
	}

	@Override
	public void delete(Jail obj) {
		// TODO Auto-generated method stub
		
	}

}