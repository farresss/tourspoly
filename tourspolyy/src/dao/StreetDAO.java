package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import tourspoly.Street;

import java.awt.Color;

public class StreetDAO extends DAO<Street> {
	
    @Override
    public ArrayList<Street> read() {
    	ResultSet rsLoyers = null;
    	ResultSet rsRues = null ;
    	HashMap<Long, int[]> loyersMap = new HashMap<>();
        ArrayList<Street> rues = new ArrayList<>();
        String requeteRues = "SELECT * FROM street";
        String requeteLoyers = "SELECT * FROM loyers";
        
        try {
            
            rsLoyers = stmt.executeQuery(requeteLoyers);
          
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        try {   
        	
        	while (rsLoyers.next()) {
        	 
            int[] loyers = new int[6];
            loyers[0] = rsLoyers.getInt("price0");
            loyers[1] = rsLoyers.getInt("price1");
            loyers[2] = rsLoyers.getInt("price2");
            loyers[3] = rsLoyers.getInt("price3");
            loyers[4] = rsLoyers.getInt("price4");
            loyers[5] = rsLoyers.getInt("price5");
            loyersMap.put(rsLoyers.getLong("id_loyer"), loyers);
        } }catch(SQLException e) {
        	e.printStackTrace();
        }
        try {
        	rsRues = stmt.executeQuery(requeteRues);
		} catch (SQLException e) {
			e.printStackTrace();
		}
        try {
        	  while (rsRues.next()) {
                  long idLoyer = rsRues.getLong("id_loyer");
                  int[] loyers = loyersMap.get(idLoyer);

                  if (loyers == null) {
                      throw new SQLException("Aucun loyer trouvé pour id_loyer=" + idLoyer);
                  }

                  String nomRue = rsRues.getString("name");
                  int prixAchat = rsRues.getInt("price");
                  int prixMaison = rsRues.getInt("house_price");
                  String col = rsRues.getString("color");
                  Color color = null;
                  if (col.contentEquals("marron") ) {
                	  color = new Color(139, 69, 19);
                  }
                  else if (col.contentEquals("bleu clair") ) {
                	  color = new Color(173, 216, 230);
                  }
                  else if (col.contentEquals("rose") ) {
                	  color = new Color(255, 105, 180);
                  }
                  else if (col.contentEquals("orange") ) {
                	  color = new Color(255, 165, 0);
                  }
                  else if (col.contentEquals("rouge") ) {
                	  color = new Color(255, 0, 0);
                  }
                  else if (col.contentEquals("jaune") ) {
                	  color = new Color(255, 215, 0);
                  }
                  else if (col.contentEquals("vert") ) {
                	  color = new Color(0, 128, 0);
                  }
                  else if (col.contentEquals("bleu fonce") ) {
                	  color = new Color(0, 0, 139);
                  }
                  //Color color = Color.decode(rsRues.getString("color")); // Exemple pour lire la couleur

                  Street rue = new Street(nomRue, prixAchat, loyers, prixMaison, color);	  
                  long id = rsRues.getLong("id_street");
                  rue.setId(id);
                  rues.add(rue);
              }
		} catch (SQLException e) {
			e.printStackTrace();
		}
        return rues;
    }

    @Override
    public Street create(Street obj) {
        // Implémentation de la création si nécessaire
        return null;
    }

    @Override
    public void update(Street s) {
    	String requete = "UPDATE street SET id_p = ?, nb_hotel = ?, nb_house = ? WHERE id_street = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, s.getJappartient().getId_bd());
            ps.setLong(4, s.getId());
            ps.setInt(2, s.getNb_hotel());
            ps.setInt(3, s.getNb_maison());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void updatenull(Street s) {
        String requete = "UPDATE street SET id_p = NULL WHERE id_street = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, s.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
   
    }

    public void update_die(Street obj) {
        // Implémentation spécifique
    }

    @Override
    public void delete(Street obj) {
        // Implémentation de la suppression si nécessaire
    }
}
