package dao;

import java.sql.*;
import java.util.ArrayList;
import tourspoly.Player;

public class PlayerDAO extends DAO<Player> {

	 @Override
	    public ArrayList<Player> read() {
	        ArrayList<Player> joueurs = new ArrayList<>();
	        String requete = "SELECT * FROM player";
	        try {
	            ResultSet rs = stmt.executeQuery(requete);
	            while (rs.next()) {
	                Player joueur = new Player(rs.getString("name"));
	                joueur.setId_bd(rs.getLong("id_p"));	       
	                joueur.setPos_j(rs.getInt("pos_j"));
	                
	                joueurs.add(joueur);
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return joueurs;
	    }

    @Override
    public Player create(Player joueur) {
        String requete = "INSERT INTO player (name,pos_j,nb_ts) VALUES (?,?,?)";

        try {
            PreparedStatement ps = connect.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, joueur.getNom());
            ps.setInt(2, joueur.getPos_j());
            ps.setInt(3, joueur.getNb_gare());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                joueur.setId_bd(rs.getLong(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return joueur;
    }
    
    @Override
    public void update(Player joueur) {//banque_id = ?,
        String requete = "UPDATE player SET  nb_ts = ? ,pos_j = ? WHERE id_p  = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setInt(1,joueur.getNb_gare());
            ps.setInt(2, joueur.getPos_j());
            ps.setLong(3, joueur.getId_bd());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    public void initialisation(Player joueur) {
    // Requête SQL pour mettre à jour les informations de la table `joueur`
    String requete = "UPDATE player " +
                     "SET id_Bank = ?, pos_j = ? " +
                     "WHERE id_p = ?";

    try {
        // Première requête : mise à jour de la table `joueur`
        PreparedStatement psJoueur = connect.prepareStatement(requete);
        psJoueur.setLong(1, joueur.getCompte().getId()); // banque_id
        psJoueur.setInt(2, joueur.getPos_j());           // pos_joueur
        psJoueur.setLong(3, joueur.getId_bd());            // joueur.id
        psJoueur.executeUpdate();


    } catch (SQLException e) {
        e.printStackTrace();
    }

}

    @Override
    public void delete(Player joueur) {
    	
        String requete = "DELETE FROM player WHERE id_p = ?";// ca va buger a resoudre
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, joueur.getId_bd());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

