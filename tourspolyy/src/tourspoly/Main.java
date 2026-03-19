package tourspoly;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JFrame;

public class Main extends JFrame {
	 
	public static void main(String[] args) {
		JFrame window = new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setResizable(false);
		window.setTitle("Tourspoly");
		
		
		Gamepanel gamepanel = new Gamepanel();
		window.add(gamepanel);
		
		window.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                // Exécuter une méthode avant la fermeture
                gamepanel.clearbd();
            }
        });
		

		
		 final GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
		   if (gd.isFullScreenSupported() && false) {
			   window.setUndecorated(true); // Retirer la barre de titre et bordures
			   window.setResizable(false); // Désactiver la redimension
		        gd.setFullScreenWindow(window); // Mettre la fenêtre en plein écran
		    } else {
		        System.out.println("Le mode plein écran n'est pas pris en charge sur cet appareil.");
		        window.pack();
		    }
		
		window.setLocationRelativeTo(null);
		window.setVisible(true);
		
		
	 }
	
}
