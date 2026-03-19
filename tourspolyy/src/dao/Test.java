package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.MysqlDataSource;

public class Test {

	public static void main(String[] args) {
		String databaseName="tourspoly";
		// Parametres de connexion : url, login, mdp
		// Port mysql avec USBWebserver:3307, xampp: 3306
		String url="jdbc:mysql://localhost:3306/"+databaseName+"?serverTimezone=UTC";
		String login="root"; // dans l'idal un login de connexion pour l'application, et non root...
		String password=""; // mot de passe avec xampp
		//String password="usbw"; // mot de passe root avec USBWebServer


		Connection cn=null;
		// Creation d'une connexion avec DriverManager
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver OK !");
			cn= DriverManager.getConnection(url, login, password);
			System.out.println("Connexion r�ussie !");
		} 
		catch (ClassNotFoundException e) {
			System.err.println("Erreur de chargement du driver");
			e.printStackTrace();
		}
		catch (SQLException e) {
			System.err.println("Erreur d'�tablissement de connexion");
			e.printStackTrace();
		}

		

		/*try {
			cn = mysqlDS.getConnection();
		} catch (SQLException e1) {
			System.err.println("Erreur de parcours de connexion");
			e1.printStackTrace();
		}*/


		// Execution de requetes
		Statement st = null;
		ResultSet rs = null;
		try {
			st = cn.createStatement();
			String sqlQuery = "SELECT * FROM train_station";
			rs = st.executeQuery(sqlQuery);
		}
		catch(SQLException e) {
			System.err.println("Erreur requ�te SQL");
			e.printStackTrace();
		}

		// Affichage du resultat
		try {
			while(rs.next()) {
				String nom = rs.getString("nom");
				int price = rs.getInt("price");
				System.out.println("_______ : " + nom +" "+ price);
			}
		}
		catch(SQLException e) {
			System.err.println("Erreur de parcours de ResultSet");
			e.printStackTrace();
		}
	}
	
}
