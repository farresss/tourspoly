package dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import tourspoly.TrainStation;

public class TrainStationDAO extends DAO<TrainStation> {

    @Override
    public ArrayList<TrainStation> read() {
        ArrayList<TrainStation> gares = new ArrayList<>();
        String requete = "SELECT * FROM train_station";
        try {
            ResultSet rs = stmt.executeQuery(requete);
            while (rs.next()) {
                TrainStation gare = new TrainStation(rs.getString("nom"), rs.getInt("prix_achat"),
                		rs.getInt("loyer"),rs.getLong("id_ts"));
              
               // gare.setJappartient(rs.get()); // Initialisation par défaut a revoir pour le connecte a un joueuur 
                gares.add(gare);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gares;
    }

    @Override
    public TrainStation create(TrainStation gare) {
        String requete = "INSERT INTO train_station (nom, loyer, prix_achat) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = connect.prepareStatement(requete, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, gare.getNom_gare());
            ps.setInt(2, gare.getLoyer());
            ps.setInt(3, gare.getPrix_achat());
       
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                gare.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return gare;
    }
    
    @Override
    public void update(TrainStation gare) {
        String requete = "UPDATE train_station SET id_p = ? WHERE id_ts = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, gare.getJappartient().getId_bd());
            ps.setLong(2, gare.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
   
    }
    
    
    public void updatenull(TrainStation gare) {
        String requete = "UPDATE train_station SET id_p = NULL WHERE id_ts = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, gare.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
   
    }

    @Override
    public void delete(TrainStation gare) {
        String requete = "DELETE FROM trainstation WHERE id = ?";
        try {
            PreparedStatement ps = connect.prepareStatement(requete);
            ps.setLong(1, gare.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    /*
    public List<TrainStation> init_garelts() { //on cree la station dans l'application et pas la base de donnée
        open();
        List <TrainStation> trainStations = new ArrayList<TrainStation>();

        List <Integer> lst = readAll();

        for(int i = 0; i< 4; i++) {

            int n = lst.size();
            int x = (int) (Math.random() * n);
            trainStations.add(create(lst.get(x)));
            lst.remove(x);
        }

        return trainStations;
    }*/
}




  
