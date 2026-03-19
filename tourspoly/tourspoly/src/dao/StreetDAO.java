package dao;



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
                  //Color color = Color.decode(rsRues.getString("color")); // Exemple pour lire la couleur

                  Street rue = new Street(nomRue, prixAchat, loyers, prixMaison, null);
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
    public void update(Street obj) {
        // Implémentation de la mise à jour si nécessaire
    }

    public void update_die(Street obj) {
        // Implémentation spécifique
    }

    @Override
    public void delete(Street obj) {
        // Implémentation de la suppression si nécessaire
    }
}
