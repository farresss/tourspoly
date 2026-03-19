package dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import javax.swing.ImageIcon;

import tourspoly.Player;

public class AssetsDAO extends DAO<ImageIcon>{
	ResultSet rs;

	@Override
	public ArrayList<ImageIcon> read() {
		 ArrayList<ImageIcon> assets = new ArrayList<>();
	     String requete = "SELECT * FROM assets";
         try {
            rs = stmt.executeQuery(requete);
   
         } catch (SQLException e) {
            e.printStackTrace();
         }
         
         try {
        	 while (rs.next()) {
                 String path = rs.getString("chemin");        
                 assets.add(new ImageIcon(path));
        	 }
            }catch (SQLException e) {
             e.printStackTrace();
          }
         return assets;
	}

	@Override
	public ImageIcon create(ImageIcon obj) {
		return null;
	}

	@Override
	public void update(ImageIcon obj) {
	}

	@Override
	public void delete(ImageIcon obj) {	
	}

}
