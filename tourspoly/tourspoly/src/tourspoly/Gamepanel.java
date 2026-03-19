package tourspoly;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.border.BevelBorder;

import dao.TrainStationDAO;
import dao.Train_stationDAO;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


public class Gamepanel extends JPanel implements Runnable {
	
    final int casewidht = 95;  // taille case plateau
    final int caseheight = 120;

    //GraphicsDevice gd = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice();
    //DisplayMode dm = gd.getDisplayMode(); // Mode d'affichage actuel
    Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
    
    final int panelwidht = 1600;//screenSize.width;  // 9 case ligne, 6 pour info et boutondm.getHeight();
    final int panelheight = 900;//screenSize.height;  // 9 case ligne

    private JFrame parent;
    Thread gamethread;

    private Gameboard plateau;
    private int nb_joueur;
    private int nb_case;
    private List<Player> l_joueur_partie;
    private int num_tour;
    private int j_en_cours;  // index dans la liste de joueur
    private int mutex;
    private int start;
    private int v_de;
    private int v_de2;
    private boolean moving;
    private boolean turn_start_player;
    
    private boolean anim_de;
    int face_de = 5;
    private int nb_tours;
    private Timer timer;
    
    private boolean anim_de2;
    private int face_de2 = 5;
    private int nb_tours2;
    private Timer timer2;
    
    private Case case_click;
    private int cpt;
    
    final ImageIcon bg = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\424113.jpg");
    final ImageIcon img_centre = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\image_centre.png");
    final Color monopolyGreen = new Color(217, 232, 212);
    
    private int centre; 
    private int dim;


    public Gamepanel(JFrame frame) {
        this.setPreferredSize(new Dimension(panelwidht, panelheight)); // taille panel
        this.setLayout(null);         
        this.setDoubleBuffered(true);  // évite les scintillements en préparant l'affichage à l'avance
        this.start = 0;
        this.mutex = 0;
        this.turn_start_player = true;
        init_partie();
        this.case_click = null; 
        this.parent = frame; 
        this.setBackground(new Color(150, 110, 190));
    }

    public void startgamethread() {
        gamethread = new Thread(this);  // passe le gamepanel en paramètre
        gamethread.start();  // appelle automatiquement la méthode run
    }
  
    @Override
    public void run() {                   // gameloop de notre jeu
    	while (gamethread != null) {
    		long startTime = System.currentTimeMillis();
    		update();                     // mettre à jour le jeu
	           
            repaint();// l'afficher
            
            if (this.moving) {
            	try {
                	gamethread.sleep(400); // Pause de 0.8 seconde (800 ms)
                } catch (InterruptedException e) {
                    e.printStackTrace(); // Gérer l'interruption si nécessaire
                }
            }
            else {
            	displaybutton();
            }
            exit_button();
            // Pause pour limiter la fréquence à environ 60 FPS (16 ms par cycle)
            try {																					
                long frameTime = 33; // Temps cible par frame en millisecondes (~60 FPS)
                long elapsedTime = System.currentTimeMillis() - startTime;
                if (elapsedTime < frameTime) {
                	gamethread.sleep(frameTime - elapsedTime);
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
    	}
    	clear_panel();
		end();
    }

    public void update() {
    	if(this.nb_joueur == 1) {
    		this.start = 0;
    		gamethread = null;		
		}
    	else {
    		if (this.mutex == 1) {
        		
        		animde();
        		animde2();
        		
        		try {
                	gamethread.sleep(2000); // Pause de 0.8 seconde (800 ms)
                } catch (InterruptedException e) {
                    e.printStackTrace(); // Gérer l'interruption si nécessaire
                }
        		this.v_de += this.v_de2; 
        		
        		this.moving = true;
        		this.mutex = 0;	
        		clear_panel();
        		
            }
        	if(this.v_de > 0 ) {
                    deplacement_j();
                }
            	else {
            		anim_de = false;
            		anim_de2 = false;
            		this.moving = false;
            		afficher_c_sous_souris();
            	}
    	}	
    }

    public void deplacement_j() {                   // anim deplacement, si case depart ajout 200, payement de loyer, envoie en prison, et recup argent free_parking
    	this.l_joueur_partie.get(this.j_en_cours).deplacer(1, this.plateau);
    	if(this.l_joueur_partie.get(this.j_en_cours).getPos_j() == 0) {
    		this.l_joueur_partie.get(this.j_en_cours).getCompte().setSolde(200);
        }
 
    	this.v_de--;
    	if(v_de == 0) {
    		Case case_en_cours = this.plateau.getPlt().get(this.l_joueur_partie.get(this.j_en_cours).getPos_j());
    		if( case_en_cours instanceof Street && !((Street) case_en_cours).pasAcheter() && ((Street) case_en_cours).getJappartient() != this.l_joueur_partie.get(this.j_en_cours) ) {
            	clear_panel();
            	this.l_joueur_partie.get(this.j_en_cours).payer_loyer((Street) case_en_cours);
            	if (this.l_joueur_partie.get(this.j_en_cours).getCompte().getSolde() < - 500) {
            		JOptionPane.showMessageDialog(parent, "Les poches vides, Vous etes elimine", "LOOSER", JOptionPane.WARNING_MESSAGE);
            		case_en_cours.getL_joueur().remove(this.l_joueur_partie.get(this.j_en_cours));
            		this.remove_player(this.l_joueur_partie.get(this.j_en_cours));
            	}
            }
    		else if(case_en_cours instanceof Chance) {
    			int n = ((Chance)case_en_cours).getPaquet_de_carte().size();
                int x = (int) (Math.random() * n);
                CardChance cc = ((Chance)case_en_cours).getPaquet_de_carte().get(x);
                JOptionPane.showMessageDialog(parent, cc.getTexte(), "CHANCE", JOptionPane.WARNING_MESSAGE);
                this.l_joueur_partie.get(this.j_en_cours).execute_card(cc, (FreeParking) this.plateau.getPlt().get(plateau.getTaille_p() / 2) );
            }
    		else if(case_en_cours instanceof Fortune) {
    			int n = ((Fortune)case_en_cours).getPaquet_de_carte().size();
                int x = (int) (Math.random() * n);
                CardFortune fc = ((Fortune)case_en_cours).getPaquet_de_carte().get(x);
                JOptionPane.showMessageDialog(parent, fc.getTexte(), "CHANCE", JOptionPane.WARNING_MESSAGE);
                if(fc.getValue() > 0) {
                	this.v_de = fc.getValue();
                }
                else {
                	this.l_joueur_partie.get(this.j_en_cours).deplacer(fc.getValue(), this.plateau);
                }
            }
            else if(case_en_cours instanceof GoToJail){
            	repaint();
            	try {
                	Thread.sleep(1000); // Pause de 0.8 seconde (800 ms)
                } catch (InterruptedException e) {
                    e.printStackTrace(); // Gérer l'interruption si nécessaire
                }
        		this.v_de = plateau.getTaille_p() / 2;
        		Jail jail = (Jail)(this.plateau.getPlt().get(plateau.getTaille_p() / 4));
        		jail.ajouterPrisonnier(this.l_joueur_partie.get(this.j_en_cours));   
        		
        		 JOptionPane.showMessageDialog(parent, "LOOSER", "Allez en prison", JOptionPane.WARNING_MESSAGE);
                
        		deplacement_j();
        	}
            else if (case_en_cours instanceof FreeParking) {
            	repaint();
            	FreeParking fp = (FreeParking)case_en_cours;
            	this.l_joueur_partie.get(this.j_en_cours).getCompte().setSolde( fp.getMontant() );
            	JOptionPane.showMessageDialog(parent, "Vous recuperez l'argent", "Parc Gratuit", JOptionPane.WARNING_MESSAGE);
            	fp.resetMontant();
            }
    	}
    	
    }
	
    
    // paint // 
    @Override
    public void paintComponent(Graphics g) {
    	super.paintComponent(g);
        
    	//g.drawImage(bg.getImage(), 0, 0, this.panelwidht, this.panelheight, this); // image fond
    	
    	Graphics2D g2d = (Graphics2D) g;
    	g2d.setStroke(new BasicStroke(1));
       
        int dmhboard =  this.panelheight - 10;
        int dmwboard =  dmhboard;
        int hauteur = 130;   // Hauteur de chaque rectangle
        int n = nb_case / 4;
        int lar =  (dmhboard - 2 * hauteur) / (n - 1 );  
        int x = (this.panelwidht / 16 * 2) + dmwboard - hauteur ;  // Position de départ en X       dmwboard - 130
        int y = dmhboard - hauteur + 5;  // Position de départ en Y
        if(this.plateau == null) {  // evite probleme de division 
        	this.nb_case = 32;
        }
        
        ImageIcon img;
        Case c; 
        int taille; 
        if(this.start == 1) {         // si patie a commence
        	Case c_haut = this.plateau.getPlt().get(n * 2);
        	Case c_bas = this.plateau.getPlt().get(0);
        	g2d.setStroke(new BasicStroke(2));
        	g2d.drawRect(c_haut.getPos_x_start() - 1, c_haut.getPos_y_start() - 1, dmhboard + 3, dmhboard + 3);
        	g2d.setStroke(new BasicStroke(1));
        	g2d.drawImage(img_centre.getImage(), c_haut.getPos_x_end(), c_haut.getPos_y_end(), c_bas.getPos_x_start() - c_haut.getPos_x_end(), c_bas.getPos_y_start() - c_haut.getPos_y_end(),  this); // image fond
        	for (int i = 0; i < nb_case; i++) {
	        	
	        	c = plateau.getPlt().get(i);
	        	taille = c.getL_joueur().size();
	        	
	        	// ligne bas -> case + couleur rue + nom rue //
	        	if (i < n ) {                                               
	            	if(i % n == 0) { // dessine le  carre
	            		draw_case(c, true, x, y, hauteur, hauteur, g2d);
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = hauteur / 5;
				                g2d.drawImage(img.getImage(), x + 3 + (j * (dim)), y + hauteur / 2 - dim, dim, dim * 2, this);
			            	}
			            }
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + hauteur);
		                c.setPos_y_end(y + hauteur);
		                x -= lar;
	    			}
	    			else { 
	    				g2d.setColor(Color.black);
		                g2d.drawRect(x , y, lar, hauteur); 
		                g2d.setColor(monopolyGreen);
		                g2d.fillRect(x + 1, y + 1, lar - 1, hauteur - 1);
		                
		                // affichage rue //
		                if (c instanceof Street) {
		                    draw_street((Street) c, true, false, 1, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof TrainStation) {
		                	draw_gare((TrainStation) c, true, false, 1, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Chance) {
		                	draw_chance_fortune(c, 1, 1, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Fortune) {
		                	draw_chance_fortune(c, 2, 1, x, y, lar, hauteur, g2d);
		                }
		                
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = lar / 5;
				                g2d.drawImage(img.getImage(), x + 3 + (j * (dim)), y + hauteur - dim * 2, dim, dim * 2, this);
			            	}
			            	
			            }
		                
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + lar);
		                c.setPos_y_end(y + hauteur);
		                x -=  lar ;
	    			}
	            }
	        	// colonne gauche -> case + couleur rue + nom rue //
	            else if (i < n * 2 ) {               
	            	if(i % n == 0) { // dessine le  carre
	            		x = x + lar - hauteur;
	            		draw_case(c, true, x, y, hauteur, hauteur, g2d);
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		if (c.getL_joueur().get(j).in_jail((Jail) this.plateau.getPlt().get(this.plateau.getTaille_p() / 4))) {
			            			int dim = (hauteur - 30) / 5 ;
					                g2d.drawImage(img.getImage(), x + 30 + (j * (dim)), y + 5, dim, dim * 2, this);
			            		}else {
					                int dim = hauteur / 10;
					                g2d.drawImage(img.getImage(), x + 5 , y + (j * (dim * 2)), dim, dim * 2, this);
			            		}
			            	}
			            }
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + hauteur);
		                c.setPos_y_end(y + hauteur);
		                y -=  lar;
	    			}
	    			else { 
	    				g2d.setColor(Color.black);
		                g2d.drawRect(x , y, hauteur, lar);  
		                g2d.setColor(monopolyGreen);
		                g2d.fillRect(x + 1, y + 1, hauteur - 1, lar - 1);
		                
		                // affichage rue //
		                if (c instanceof Street) {
		                	draw_street((Street) c, true, false, 2, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof TrainStation) {
		                	draw_gare((TrainStation) c, true, false, 2, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Chance) {
		                	draw_chance_fortune(c, 1, 2, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Fortune) {
		                	draw_chance_fortune(c, 2, 2, x, y, lar, hauteur, g2d);
		                }
		                
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = lar / 5;
				                g2d.drawImage(img.getImage(), x + 3 + (j * (dim)), y + lar - dim * 2, dim, dim * 2, this);
			            	}
			            }
		                
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + hauteur);
		                c.setPos_y_end(y + lar);
		                y -= lar ;
	    			}
	            }
	        	// ligne haut -> case + couleur rue + nom rue //
	            else if (i < n * 3 ) {
	            	if(i % n == 0) { // dessine le  carre
	            		y = y + lar - hauteur;
	            		draw_case(c, true, x, y, hauteur, hauteur, g2d);
	            		// affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = hauteur / 5;
			            		g2d.drawImage(img.getImage(), x + 3 + (j * (dim)), y + hauteur / 2 - dim, dim, dim * 2, this);
			            	}
			            }
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + hauteur);
		                c.setPos_y_end(y + hauteur);
		                
	            		x += hauteur ;
	    			}
	    			else { 
	    				g2d.setColor(Color.black);
		                g2d.drawRect(x , y, lar, hauteur);  
		                g2d.setColor(monopolyGreen);
		                g2d.fillRect(x + 1, y + 1, lar - 1, hauteur - 1);
		                
		                // affichage rue //
		                if (c instanceof Street) {
		                	draw_street((Street) c, true, false, 3, x, y, lar, hauteur, g2d);
		                }
		                
		                if (c instanceof TrainStation) {
		                	draw_gare((TrainStation) c, true, false, 3, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Chance) {
		                	draw_chance_fortune(c, 1, 3, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Fortune) {
		                	draw_chance_fortune(c, 2, 3, x, y, lar, hauteur, g2d);
		                }
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = lar / 5;
				                g2d.drawImage(img.getImage(), x + 3 + (j * (dim)), y + 5, dim, dim * 2, this);
			            	}
			            }
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + lar);
		                c.setPos_y_end(y + hauteur);
		                x += lar ;
	    			}
	            }
	        	// colonne droit -> case + couleur rue + nom rue //
	            else {
	            	if(i % n == 0) { // dessine le  carre
	            		draw_case(c, true, x, y, hauteur, hauteur, g2d);
		                
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = hauteur / 5;
			            		g2d.drawImage(img.getImage(), x + 3 + (j * (dim)), y + hauteur / 2 - dim, dim, dim * 2, this);
			            	}
			            }
		                
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + hauteur);
		                c.setPos_y_end(y + hauteur);
		                y +=  hauteur;
	    			}
	    			else { 
	    				g2d.setColor(Color.black);
		                g2d.drawRect(x , y, hauteur, lar);  
		                g2d.setColor(monopolyGreen);
		                g2d.fillRect(x + 1, y + 1, hauteur - 1, lar - 1);
		                
		                // affichage rue // 
		                if (c instanceof Street) {
		                	draw_street((Street) c, true, false, 4, x, y, lar, hauteur, g2d);  
		                }
		                if (c instanceof TrainStation) {
		                	draw_gare((TrainStation) c, true, false, 4, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Chance) {
		                	draw_chance_fortune(c, 1, 4, x, y, lar, hauteur, g2d);
		                }
		                if (c instanceof Fortune) {
		                	draw_chance_fortune(c, 2, 4, x, y, lar, hauteur, g2d);
		                }
		                
		                // affichage joueur // 
		                if(taille != 0) {
			            	for(int j = 0; j < taille; j++ ) {
			            		img = c.getL_joueur().get(j).getPion();
			            		int dim = lar / 5;
			            		g2d.drawImage(img.getImage(), x + hauteur - dim - (j * (dim)), y + lar - dim * 2, dim, dim * 2, this);
			            	}
			            }
		                
		                c.setPos_x_start(x);
		                c.setPos_y_start(y);
		                c.setPos_x_end(x + hauteur);
		                c.setPos_y_end(y + lar);
		                y += lar ;
	    			}     
	            }
	        }
	        
        	centre = this.panelwidht - ((this.panelwidht - this.plateau.getPlt().get(0).getPos_x_end() + 2) / 2);
            dim = (this.panelwidht - (this.plateau.getPlt().get(0).getPos_x_end() + 2)) / 3;
            
	        // zoom case en cours //
	        c = this.plateau.getPlt().get(this.l_joueur_partie.get(this.j_en_cours).getPos_j());
	        int centre = this.panelwidht - (this.panelwidht - this.plateau.getPlt().get(0).getPos_x_end() + 2) / 2;
	        int dim = (this.panelwidht - (this.plateau.getPlt().get(0).getPos_x_end() + 2)) / 2;
	        if(this.case_click != null) {
	        	if (this.case_click instanceof Street || this.case_click instanceof TrainStation) {
	        		draw_case(this.case_click, true, centre - dim / 2, 50, dim, dim / 2 *3, g2d);
	        	}
	        	else {
	        		draw_case(this.case_click, true, centre - dim / 2, 50, dim, dim, g2d);
	        	}
	        }
	        else  {
	        	if (c instanceof Street || c instanceof TrainStation) {
	        		draw_case(c, true, centre - dim / 2, 50, dim, dim / 2 *3, g2d);
	        	}
	        	else {
	        		draw_case(c, true, centre - dim / 2, 50, dim, dim, g2d);
	        	}
	        }

	        // pseudo joueur bas-gauche // 
	        Font font = new Font("Arial", Font.PLAIN, 18); // Police Arial, taille 24
            g2d.setFont(font);
	        taille = Gamepanel.this.l_joueur_partie.size();
	        x =  15;      
            int ystart = this.panelheight / 2; 
            dim = 20;
            for (int i = 0; i < taille; i++) {
            	String psd = Gamepanel.this.l_joueur_partie.get(i).getNom(); 
                y = ystart + i * (dim * 2) + 5 ; // Position verticale pour chaque joueur
                img = l_joueur_partie.get(i).getPion();
        		g2d.drawImage(img.getImage(), x , y, dim, dim * 2, this);

                g2d.setColor(Color.black); 
                int psdhauteur= g2d.getFontMetrics().getAscent(); // Hauteur du texte 
                g2d.drawString(psd, x + dim + 5, y + (psdhauteur / 2) + dim); // aligne le psd et le cercle 
            }
            
            // info partie haut-gauche //
            g2d.setStroke(new BasicStroke(3));
        	g2d.drawRect(x - 7, 8, this.panelwidht / 16 * 2 - 37, 83);
        	g2d.setStroke(new BasicStroke(1));
            g2d.setColor(monopolyGreen);
            g2d.fillRect(x - 5, 10, this.panelwidht / 16 * 2 - 40, 80);
            g2d.setColor(Color.black);
            
            String turnnumber = "Tour : " + Gamepanel.this.num_tour; 
            g2d.drawString(turnnumber, x, 30); 
            
            String player = this.l_joueur_partie.get(this.j_en_cours).getNom() + " JOUEZ"; 
            g2d.drawString(player, x, 50); 
            
            String solde = "Solde : " + this.l_joueur_partie.get(this.j_en_cours).getCompte().getSolde(); 
            g2d.drawString(solde, x, 70); 
            
            // affiche les cases du joueur // 
            List<Case> t = this.l_joueur_partie.get(this.j_en_cours).getBiens();
            for (int j = 0 ; j < t.size() ; j++) {
            	draw_case( t.get(j), false, x + (j * 35), 130, 30, 35, g2d);
            } 
            
            int taille_de = 50;
            int x_de =  c_haut.getPos_x_end() + (c_bas.getPos_x_start() - c_haut.getPos_x_end()) / 2 ; 
            int y_de =  c_haut.getPos_y_end() + (c_bas.getPos_y_start() - c_haut.getPos_y_end()) / 2  - 25;              
            if (anim_de) {
                ImageIcon imgde = faces[face_de - 1];
                g.drawImage(imgde.getImage(), x_de - 52 , y_de, taille_de, taille_de, this);
            }
            if (anim_de2) {
                ImageIcon imgde = faces[face_de2 - 1];
                g.drawImage(imgde.getImage(), x_de + 2, y_de, taille_de, taille_de, this);
            }
            
            
        } 
    }
    
    public void draw_case(Case c, boolean affichage_str,int x, int y, int w, int h,  Graphics g2d) {
        	g2d.setColor(Color.black); 
            g2d.drawRect(x, y, w, h);
            g2d.setColor(monopolyGreen); 
            g2d.fillRect(x + 1, y + 1, w - 1, h - 1);
            
            if (c instanceof Street) {
            	draw_street((Street) c, false,affichage_str, 1, x, y, w, h, g2d);
            }
            else if (c instanceof TrainStation) {
            	draw_gare((TrainStation) c, false, affichage_str, 1, x, y, w, h, g2d);
            }
            else if (c instanceof Jail) {
            	ImageIcon img = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\le_hebs.png") ;
                g2d.drawImage(img.getImage(), x + h / 5, y, w - h / 5, h - h / 5, this);
            }
            else if (c instanceof FreeParking) {
            	ImageIcon img= new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\parc_gratuit.png") ;
            	g2d.drawImage(img.getImage(), x + 1, y + 1, w - 1, h - 1, this);
            }
            else if (c instanceof GoToJail) {
            	ImageIcon img= new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\aller_mathis.png") ;
            	g2d.drawImage(img.getImage(), x + 1, y + 1, w - 1, h - 1, this);
            }
            else if(c instanceof Chance || c instanceof Fortune) {
            	
            }
            else {
            	ImageIcon img= new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\depart.png") ;
            	g2d.drawImage(img.getImage(), x + 1, y + 1, w - 1, h - 1, this);
            }
    }

    public void draw_gare(TrainStation ts, boolean str, boolean info, int emplacement, int x, int y,int lar, int hauteur, Graphics g2d) {
    	ImageIcon img = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\gare.png");
    	g2d.setColor(Color.black);
    	String nomgare = ts.getNom_gare();
        int textWidth = g2d.getFontMetrics().stringWidth(nomgare);  
        Case c = ts;
        if( emplacement == 1) {
        	if(str) { 
        		g2d.drawImage(img.getImage(), c.getPos_x_start() + 1, c.getPos_y_start() + 1, c.getPos_x_end() - c.getPos_x_start() - 1, c.getPos_y_end() - c.getPos_y_start() - 1, this);
        		g2d.drawString(nomgare , x + (lar - textWidth) / 2, y + 3 + g2d.getFontMetrics().getAscent());
            }
        }
        else if( emplacement == 2) {
        	if(str) { 
        		g2d.drawImage(img.getImage(), c.getPos_x_start() + 1, c.getPos_y_start() + 1, c.getPos_x_end() - c.getPos_x_start() - 1, c.getPos_y_end() - c.getPos_y_start() - 1, this);
        		g2d.drawString(nomgare , x + (hauteur - textWidth) / 2, y + 3 + g2d.getFontMetrics().getAscent());	
            }
        }
        else if( emplacement == 3) {
        	if(str) { 
        		g2d.drawImage(img.getImage(), c.getPos_x_start() + 1, c.getPos_y_start() + 1, c.getPos_x_end() - c.getPos_x_start() - 1, c.getPos_y_end() - c.getPos_y_start() - 1, this);
        		if (textWidth > lar) {
            	    // si la chaine de caractere ne tient pas dans la case on la coupe en deux 
            	    int mid = nomgare.length() / 2;
            	    String part1 = nomgare.substring(0, mid);
            	    String part2 = nomgare.substring(mid);
            	    g2d.drawString(part1, x + (lar - g2d.getFontMetrics().stringWidth(part1)) / 2, y + hauteur - (g2d.getFontMetrics().getAscent()) * 2);
            	    g2d.drawString(part2, x + (lar - g2d.getFontMetrics().stringWidth(part2)) / 2, y + hauteur - g2d.getFontMetrics().getAscent());
            	} else { 
            		g2d.drawString(nomgare , x + (lar - textWidth) / 2, y + hauteur - g2d.getFontMetrics().getAscent());
            	}
            }
        }
        else {
        	if(str) { 
        		g2d.drawImage(img.getImage(), c.getPos_x_start() + 1, c.getPos_y_start() + 1, c.getPos_x_end() - c.getPos_x_start() - 1, c.getPos_y_end() - c.getPos_y_start() - 1, this);
        		g2d.drawString(nomgare , x + (hauteur - textWidth) / 2, y + g2d.getFontMetrics().getAscent());
            }
        }
        if(info) {
        	g2d.drawString(nomgare , x + (lar - textWidth) / 2, y + hauteur / 5 + 3 + g2d.getFontMetrics().getAscent());
        	String price1 = "prix achat : " + ts.getPrix_achat(); 
	        g2d.drawString(price1, x + 5, y + hauteur / 8 * 7); 
	        String price2 = "prix loyer : " + ts.getLoyer(); 
	        g2d.drawString(price2, x + 5, y + hauteur / 8 * 7 + g2d.getFontMetrics().getAscent());
	        if(ts.getJappartient() != null) {
	        	String player = "proprietaire : " + ts.getJappartient().getNom(); 
	        	g2d.drawString(player, x + 5, y + hauteur / 8 * 7 + 2 * g2d.getFontMetrics().getAscent());
	        }
        } 
    }

    public void draw_chance_fortune(Case c, int z, int emplacement, int x, int y,int lar, int hauteur, Graphics g) {
    	ImageIcon img;
    	if(z == 1) {
    		img = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\chance2.jpg");
    	}
    	else {
    		img = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\cdm.jpg");
    	}
    	
        if( emplacement == 1) {
            	g.drawImage(img.getImage(), c.getPos_x_start() + 1, c.getPos_y_start() + 1, c.getPos_x_end() - c.getPos_x_start() - 1, c.getPos_y_end() - c.getPos_y_start() - 1, this); 
        }
        else if( emplacement == 2) {
        	Graphics2D g2d = (Graphics2D) g;
            int xStart = c.getPos_x_start() + 1 ;
            int yStart = c.getPos_y_start() ;
            int width = c.getPos_x_end() - c.getPos_x_start() - 2;
            int height = c.getPos_y_end() - c.getPos_y_start();
            AffineTransform originalTransform = g2d.getTransform();
            // Déplacer le point d'origine pour que l'image soit dans la bonne position
            g2d.translate(xStart + width / 2, yStart + height / 2);
            // Appliquer une rotation de 90 degrés dans le sens horaire
            g2d.rotate(Math.toRadians(90));
            // Dessiner l'image en centrant autour de (0,0) après la rotation
            g2d.drawImage(img.getImage(), -height / 2, -width / 2, height, width, this);
            // Restaurer l'état initial
            g2d.setTransform(originalTransform);
        }
        else if( emplacement == 3) {
        	Graphics2D g2d = (Graphics2D) g;
            int xStart = c.getPos_x_start() +2;
            int yStart = c.getPos_y_start() + 2;
            int width = c.getPos_x_end() - c.getPos_x_start() - 2;
            int height = c.getPos_y_end() - c.getPos_y_start()  -2 ;
            // Sauvegarder l'état initial
            AffineTransform originalTransform = g2d.getTransform();
            // Déplacer le point d'origine pour que l'image soit centrée dans la zone définie
            g2d.translate(xStart + width / 2, yStart + height / 2);
            // Appliquer une rotation de 180 degrés
            g2d.rotate(Math.toRadians(180));
            // Dessiner l'image en centrant autour de (0,0) après la rotation
            g2d.drawImage(img.getImage(), -width / 2, -height / 2, width, height, this);
            // Restaurer l'état initial
            g2d.setTransform(originalTransform);
        	
        }
        else {
        	Graphics2D g2d = (Graphics2D) g;

            // Coordonnées de départ et dimensions
            int xStart = c.getPos_x_start() + 2;
            int yStart = c.getPos_y_start() + 2;
            int width = c.getPos_x_end() - c.getPos_x_start() - 2;
            int height = c.getPos_y_end() - c.getPos_y_start() - 2;
            AffineTransform originalTransform = g2d.getTransform();
            g2d.translate(xStart + width / 2, yStart + height / 2);
            g2d.rotate(Math.toRadians(270));
            g2d.drawImage(img.getImage(), -height / 2, -width / 2, height, width, this);
            g2d.setTransform(originalTransform);
        }
    }
    
    public void displaybutton() {
    	final Player player = this.l_joueur_partie.get(this.j_en_cours);
    	final Case case_en_cours = this.plateau.getPlt().get(player.getPos_j());
    	
    	JButton finirtour = new JButton("finir tour");
        finirtour.setFont(new Font("Arial", Font.BOLD, 24));
        finirtour.setBackground(monopolyGreen);
        finirtour.setForeground(Color.BLACK);
        finirtour.setBorder(BorderFactory.createBevelBorder(BevelBorder.RAISED));
        finirtour.setBounds(centre - dim / 2, this.panelheight /16 * 14, dim, 50);
        if(!this.turn_start_player || player.in_jail( (Jail) this.plateau.getPlt().get(this.plateau.getTaille_p() / 4))) {
        	this.add(finirtour);
        }
        
        
        finirtour.addActionListener(e -> {
        	if( this.j_en_cours == this.nb_joueur - 1) { 
    			this.j_en_cours = 0;
    			this.num_tour++;
    		}
    		else {
    			this.j_en_cours++;
    		}
        	this.turn_start_player = true;
        	this.case_click = null;
        	clear_panel();
        });
        
        
        
        JButton achat = new JButton("Acheter");
        achat.setFont(new Font("Arial", Font.BOLD, 17));
        achat.setBackground(monopolyGreen);
	    achat.setForeground(Color.BLACK);
	    achat.setBounds(centre - dim / 2, this.panelheight /16 * 13, dim, 50);
	    
	    if( case_en_cours instanceof Street && ((Street) case_en_cours).pasAcheter() && !this.turn_start_player && player.getCompte().getSolde() - ((Street) case_en_cours).getPrix_achat() > 0) {
	    	this.add(achat);
	    }
	    achat.addActionListener(e -> {
	    	this.l_joueur_partie.get(this.j_en_cours).acheter_rue((Street)this.plateau.getPlt().get(player.getPos_j())); 
        	if(player.getColor_nombre().get(((Street) case_en_cours).getColor()) == this.plateau.getNb_color().get(((Street) case_en_cours).getColor())){
        		for(Case bien : player.getBiens()) {
        			if (bien instanceof Street && ((Street) bien).getColor() == ((Street) case_en_cours).getColor()) {
        				int x = ((Street) case_en_cours).getLoyer();
        				((Street) bien).setLoyer(x * 2);
        			}
        		}
    		}
        	clear_panel();
	    });
	    
	    
	    JButton buy_house = new JButton("maison");
	    buy_house.setFont(new Font("Arial", Font.BOLD, 17));
	    buy_house.setBackground(monopolyGreen);
	    buy_house.setForeground(Color.BLACK);
	    buy_house.setBounds(centre - dim / 2, this.panelheight /16 * 13, dim, 50);
	    
	    
	    if(case_en_cours instanceof Street && ((Street) case_en_cours).getJappartient() == player && !this.turn_start_player  
	    		&& player.getColor_nombre().get( ((Street) case_en_cours).getColor() ) == this.plateau.getNb_color().get(((Street) case_en_cours).getColor())
	    	    && ((Street) case_en_cours).getNb_maison() < 4 && player.getCompte().getSolde() - ((Street) case_en_cours).getPrix_maison() > 0 && this.case_click == null) /*&& et que equilibre */ {
	    	cpt = 1;
	    	this.add(buy_house);
	    }
	    else if (this.case_click != null && this.case_click instanceof Street && ((Street) this.case_click).getJappartient() == player && !this.turn_start_player  
	    		&& player.getColor_nombre().get( ((Street) this.case_click).getColor() ) == this.plateau.getNb_color().get(((Street) this.case_click).getColor())
	    	    && ((Street) this.case_click).getNb_maison() < 4 && player.getCompte().getSolde() - ((Street) this.case_click).getPrix_maison() > 0) {
	    	cpt = 2;
	    	buy_house.setText("maison");
	    	this.add(buy_house);
	    }
	    buy_house.addActionListener(e -> {
	    	if(cpt ==  1) {
	    		player.acheter_maison((Street) case_en_cours);
	    	}
	    	else if(cpt == 2){
	    		player.acheter_maison((Street) this.case_click);
	    	}

	    	clear_panel();
	    });
	    
	    
	    JButton buy_hotel = new JButton("hotel");
	    buy_hotel.setFont(new Font("Arial", Font.BOLD, 17));
	    buy_hotel.setBackground(monopolyGreen);
	    buy_hotel.setForeground(Color.BLACK);
	    buy_hotel.setBounds(((this.panelwidht / 16) * 15 - 200) , this.panelheight / 16 * 13, 200, 50);
	    if(case_en_cours instanceof Street && ((Street) case_en_cours).getJappartient() == player && !this.turn_start_player  && ((Street) case_en_cours).getNb_maison() == 4 && player.getCompte().getSolde() - ((Street) case_en_cours).getPrix_maison() > 0 &&  ((Street) case_en_cours).getNb_hotel() < 1) {
	    	this.add(buy_hotel);
	    	cpt = 3;
	    }else if(this.case_click instanceof Street && ((Street) this.case_click).getJappartient() == player && !this.turn_start_player  && ((Street) this.case_click).getNb_maison() == 4 && player.getCompte().getSolde() - ((Street) this.case_click).getPrix_maison() > 0 &&  ((Street) this.case_click).getNb_hotel() < 1) {
	    	cpt = 4;
	    	this.add(buy_hotel);
	    }
	    
	    buy_hotel.addActionListener(e -> {
	    	if(cpt ==  3) {
	    		player.acheter_hotel((Street)case_en_cours);
	    	}
	    	else if(cpt == 4){
	    		player.acheter_hotel((Street)this.case_click);
	    	}
	    	clear_panel();
	    });
	    
	    
	    JButton buy_ts = new JButton("Gare");
	    buy_ts.setFont(new Font("Arial", Font.BOLD, 17));
	    buy_ts.setBackground(Color.WHITE);
	    buy_ts.setForeground(Color.BLACK);
	    buy_ts.setBounds(centre - dim / 2, this.panelheight /16 * 13, dim, 50);
	    if( case_en_cours instanceof TrainStation && ((TrainStation) case_en_cours).pasAcheter() && !this.turn_start_player && player.getCompte().getSolde() - ((TrainStation) case_en_cours).getPrix_achat() > 0) {
	    	this.add(buy_ts);
	    }
	    buy_ts.addActionListener(e -> {
	    	this.l_joueur_partie.get(this.j_en_cours).acheter_gare((TrainStation)this.plateau.getPlt().get(player.getPos_j())); 
        	for(Case bien : player.getBiens()) {
    			if (bien instanceof TrainStation) {
    				int x = ((TrainStation) case_en_cours).getLoyer();
    				((TrainStation) bien).setLoyer(x * player.getNb_gare());
    			}
    		}
        	clear_panel();
	    });
	    
	    
	    // prison //
	    JButton buy_exit = new JButton("sortir");
	    buy_exit.setFont(new Font("Arial", Font.BOLD, 17));
	    buy_exit.setBackground(Color.WHITE);
	    buy_exit.setForeground(Color.BLACK);
	    buy_exit.setBounds(centre - dim / 2, this.panelheight /16 * 13, dim, 50);
	    
	    if( case_en_cours instanceof Jail && ((Jail) case_en_cours).estEnPrison(player) && this.turn_start_player && player.getCompte().getSolde() - 350 > 0) {
	    	this.add(buy_exit);
	    }
	    buy_exit.addActionListener(e -> {
	    	player.exitjail(((Jail) case_en_cours)); 
        	clear_panel();
	    });
	    
	    
	    JButton lde = new JButton("lancer de");
	    lde.setFont(new Font("Arial", Font.BOLD, 24));
	    lde.setBackground(this.monopolyGreen);
	    lde.setForeground(Color.BLACK);
	    lde.setBounds(centre - dim / 2, this.panelheight /16 * 12, dim, 50);
	    if(this.turn_start_player && !player.in_jail( (Jail) this.plateau.getPlt().get(this.plateau.getTaille_p() / 4))) {
	    	this.add(lde);
	    }
        lde.addActionListener(e -> {
        	this.mutex = 1;
        	this.turn_start_player = false;
        	this.case_click = null;
        	clear_panel();
        });
    }
    
    public void exit_button() {
    	JButton closeButton = new JButton("X");
        closeButton.setBackground(Color.RED);
        closeButton.setForeground(Color.WHITE);
        closeButton.setBounds((this.panelwidht - 35), 0, 35, 25);
        this.add(closeButton);

        // Action pour fermer la fenêtre
        closeButton.addActionListener((ActionEvent e) -> {
            System.exit(0); // Ferme l'application
        });
    }
    
    public void afficher_c_sous_souris() {
    	this.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
            	for(Case c : Gamepanel.this.plateau.getPlt()) {                          //methode pas du tout optimal en perfomance mais tres simple
                	if(x > c.getPos_x_start() && x < c.getPos_x_end() && y > c.getPos_y_start() && y < c.getPos_y_end() ) {
                		//if(c instanceof Street || c instanceof Train_station) {	
                			Gamepanel.this.case_click = c;
                			clear_panel();
                    	//}
                	}
                }
            }
        });
    }
    
    public void draw_street(Street street, boolean str,boolean info, int emplacement, int x, int y,int lar, int hauteur, Graphics g) {
    	if(emplacement == 1) {
        	g.setColor(Color.black);
        	g.drawRect(x, y, lar, hauteur / 5);
        	g.setColor(street.getColor());
            g.fillRect(x + 1, y + 1, lar - 1, hauteur / 5 - 1);
            if (str) {
            	 g.setColor(Color.black); // Couleur du texte
                 String nomRue = street.getNom_rue();
                 int textWidth = g.getFontMetrics().stringWidth(nomRue);   
                 if (textWidth > lar) {
                	    // si la chaine de caractere ne tient pas dans la case on la coupe en deux 
                	    int mid = nomRue.length() / 2;
                	    String part1 = nomRue.substring(0, mid);
                	    String part2 = nomRue.substring(mid);
                	    g.drawString(part1, x + (lar - g.getFontMetrics().stringWidth(part1)) / 2, y + hauteur / 5 + 3 + g.getFontMetrics().getAscent());
                	    g.drawString(part2, x + (lar - g.getFontMetrics().stringWidth(part2)) / 2, y + hauteur / 5 + 3 + g.getFontMetrics().getAscent() + g.getFontMetrics().getHeight());
                	} else { 
                	    g.drawString(nomRue , x + (lar - textWidth) / 2, y + hauteur / 5 + 3 + g.getFontMetrics().getAscent());
                	}
            	// maison hotel //                
                if(street.getNb_hotel() == 1) {
                	ImageIcon hotel = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\hotel.png");
                	int dim = lar / 16 * 5;
                	g.drawImage(hotel.getImage(), x + 5, y +  5+ (hauteur - dim) / 2, dim, dim, this);
                }else {
                	ImageIcon maison = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\maison.png");
                	for(int z = 0; z < street.getNb_maison(); z++) {
                		int dim = lar / 16 * 3;
                		g.drawImage(maison.getImage(), x + 5 +z * dim, y + (hauteur - dim) / 2, dim, dim, this);
    	        	}  
                } 
            }
    	}
    	else if (emplacement == 2) {
        	g.setColor(Color.black);
        	g.drawRect(x + (hauteur / 5) * 4, y,  hauteur / 5, lar);
        	g.setColor(street.getColor());
            g.fillRect(x + (hauteur / 5) * 4 + 1 , y + 1, hauteur / 5 - 1, lar - 1);
            if (str) {
            	String nomRue = street.getNom_rue();
                int textWidth = g.getFontMetrics().stringWidth(nomRue);
                g.setColor(Color.black);
                g.drawString(nomRue , x - 3 + (hauteur / 5) * 4 - textWidth, y + 3 + g.getFontMetrics().getAscent());
	            // maison hotel //
	            if(street.getNb_hotel() == 1) {
	            	ImageIcon hotel = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\hotel.png");
	            	int dim = lar / 16 * 5;
                	g.drawImage(hotel.getImage(), x - dim + (hauteur / 5) * 4, y + 5 + (lar - dim) / 2, dim, dim, this);
	            }else {
	            	ImageIcon maison = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\maison.png");
	            	for(int z = 0; z < street.getNb_maison(); z++) {
	                	int dim = lar / 16 * 3;
	                	g.drawImage(maison.getImage(), x - dim + (hauteur / 5) * 4 - z * dim, y + (lar - dim) / 2, dim, dim, this);
		        	}
	            }
            }
    	}
    	else if(emplacement == 3) {
    		g.setColor(Color.black);
        	g.drawRect(x, y + hauteur / 5 * 4, lar, hauteur / 5);
        	g.setColor(street.getColor());
            g.fillRect(x + 1, y + 1 + hauteur / 5 * 4, lar - 1, hauteur / 5 - 1);
            if (str) {
            	String nomRue = street.getNom_rue();
                int textWidth = g.getFontMetrics().stringWidth(nomRue);
                g.setColor(Color.black);
                if (textWidth > lar) {
            	    // si la chaine de caractere ne tient pas dans la case on la coupe en deux 
            	    int mid = nomRue.length() / 2;
            	    String part1 = nomRue.substring(0, mid);
            	    String part2 = nomRue.substring(mid);
            	    g.drawString(part1, x + (lar - g.getFontMetrics().stringWidth(part1)) / 2, y + hauteur / 5  * 4 + 3 - (g.getFontMetrics().getAscent()) * 2);
            	    g.drawString(part2, x + (lar - g.getFontMetrics().stringWidth(part2)) / 2, y + hauteur / 5 * 4 + 3 - g.getFontMetrics().getAscent());
            	} else { 
            		g.drawString(nomRue , x + (lar - textWidth) / 2, y + hauteur / 5 * 4 + 3 - g.getFontMetrics().getAscent());
            	}
	            // maison hotel //
	            if(street.getNb_hotel() == 1) {
	            	ImageIcon hotel = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\hotel.png");
	            	int dim = lar / 16 * 5;
            		g.drawImage(hotel.getImage(), x + 5, y + 5 + (hauteur - dim) / 2, dim, dim, this);
	            }else {
	            	for(int z = 0; z < street.getNb_maison(); z++) {
	            		ImageIcon maison = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\maison.png");
	            		int dim = lar / 16 * 3;
                		g.drawImage(maison.getImage(), x + 5 +z * dim, y + (hauteur - dim) / 2, dim, dim, this);
		        	}
	            }
            }
    	}
    	else {
    		g.setColor(Color.black);
        	g.drawRect(x, y, hauteur / 5, lar);
        	g.setColor(street.getColor());
            g.fillRect(x + 1, y + 1, hauteur / 5 - 1, lar - 1);
            if (str) {
            	String nomRue = street.getNom_rue();
                int textWidth = g.getFontMetrics().stringWidth(nomRue);
                g.setColor(Color.black);
                g.drawString(nomRue , x + 3 + (hauteur / 5) * 4 - textWidth, y + 3 + g.getFontMetrics().getAscent());
	            // maison hotel //
	            if(street.getNb_hotel() == 1) {
	            	ImageIcon hotel = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\hotel.png");
	            	int dim = lar / 16 * 5;
	            	g.drawImage(hotel.getImage(), x + hauteur / 5, y + 5 + (lar - dim) / 2, dim, dim, this);
	            }else {
	            	for(int z = 0; z < street.getNb_maison(); z++) {
	            		ImageIcon maison = new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\maison.png");
	            		int dim = lar / 16 * 3;
	                	g.drawImage(maison.getImage(), x + hauteur / 5 + z * dim, y + (lar - dim) / 2, dim, dim, this);
		        	}
	            } 
            }
    	}
    	
    	if (info) {
    		g.setColor(Color.black); // Couleur du texte
            String nomRue = street.getNom_rue();
            int textWidth = g.getFontMetrics().stringWidth(nomRue);   
            g.drawString(nomRue , x + (lar - textWidth) / 2, y + hauteur / 5 + 3 + g.getFontMetrics().getAscent());
    		String price1 = "prix achat : " + street.getPrix_achat(); 
	        g.drawString(price1, x + 5, y + hauteur / 8 * 7); 
	        String price2 = "prix loyer : " + street.getLoyer(); 
	        g.drawString(price2, x + 5, y + hauteur / 8 * 7 + g.getFontMetrics().getAscent());
	        if(street.getJappartient() != null) {
	        	String player = "proprietaire : " + street.getJappartient().getNom(); 
	            g.drawString(player, x + 5, y + hauteur / 8 * 7 + 2 * g.getFontMetrics().getAscent());
	            if(street.getNb_maison() < 4) {
	            	String price_maison = "prix maison : " + street.getPrix_maison(); 
			        g.drawString(price_maison, x + 5, y + hauteur / 8 * 7 + 3 * g.getFontMetrics().getAscent());
	            }
	            else {
	            	String p = "prix hotel : " + street.getPrix_maison(); 
			        g.drawString(p, x + 5, y + hauteur / 8 * 7 + 3 * g.getFontMetrics().getAscent());
	            }
	        }
    	}
    	
    }
    
    public void remove_player(Player p) {
    	p.end_player();
    	this.l_joueur_partie.remove(p);
    	this.nb_joueur -= 1;
    	if( this.j_en_cours -1 < 0) { 
			this.j_en_cours = this.nb_joueur - 1;
		}
		else {
			this.j_en_cours -= 1;
		}
    }
    
    public void animde() {
        anim_de = true;

    	nb_tours = 0;
    	timer = new Timer(100, new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 if (nb_tours < 10) {
                     face_de = (int) (Math.random() * 6) + 1; 
                     nb_tours++;
                     repaint(); 
                 } else{
                     nb_tours = 0;
                     v_de = 0;

                     timer.stop(); 
                     repaint(); 
                 }
             }
         });

         timer.start(); 
     }
    
    public void animde2() {
        anim_de2 = true;

        nb_tours2 = 0;
        timer2 = new Timer(100, new ActionListener() {
             public void actionPerformed(ActionEvent e) {
                 if (nb_tours2 < 10) {
                     face_de2 = (int) (Math.random() * 6) + 1; 
                     nb_tours2++;
                     repaint(); 
                 } else{
                     nb_tours2 = 0;
                     v_de2 = 1;
                     timer2.stop(); 
                     repaint(); 
                 }
             }
         });

         timer2.start(); 
     }

    public void clear_panel() {
		this.removeAll();     // Supprimer tous les composants
		exit_button();
		this.revalidate();
		this.repaint();
	}
      
    public void init_partie() {
        // Titre du jeu
        JLabel titre = new JLabel("TOURSPOLY", SwingConstants.CENTER);
        titre.setForeground(Color.black);
        titre.setFont(new Font("Arial", Font.BOLD, 36));
        titre.setBounds((this.panelwidht) / 2 - 200, 50, 400, 50); // centré
        this.add(titre);

        // Lab de texte 1
        JLabel nbc = new JLabel("Nombre de cases :", SwingConstants.CENTER);
        nbc.setForeground(Color.black);
        nbc.setFont(new Font("Arial", Font.PLAIN, 18));
        // Calculer largeur texte
        FontMetrics metrics = nbc.getFontMetrics(nbc.getFont());
        int textWidth = metrics.stringWidth(nbc.getText());
        nbc.setBounds(this.panelwidht / 2 - 400, 150, textWidth, 50);
        this.add(nbc);

        // Champ de texte 1
        JTextField input1 = new JTextField();
        input1.setFont(new Font("Arial", Font.PLAIN, 18));
        input1.setHorizontalAlignment(JTextField.CENTER);
        input1.setBounds((this.panelwidht - 400) / 2, 150, 400, 40);
        this.add(input1);

        // Lab de texte 2
        JLabel nbj = new JLabel("Nombre de joueurs :", SwingConstants.CENTER);
        nbj.setForeground(Color.black);
        nbj.setFont(new Font("Arial", Font.PLAIN, 18));
        metrics = nbj.getFontMetrics(nbj.getFont());
        textWidth = metrics.stringWidth(nbj.getText());
        nbj.setBounds(this.panelwidht / 2 - 400, 210, textWidth, 50);
        this.add(nbj);

        // Champ de texte 2
        JTextField input2 = new JTextField();
        input2.setFont(new Font("Arial", Font.PLAIN, 18));
        input2.setHorizontalAlignment(JTextField.CENTER);
        input2.setBounds((this.panelwidht - 400) / 2, 210, 400, 40);
        this.add(input2);

        // Bouton "Lancer"
        JButton boutonLancer = new JButton("Lancer");
        boutonLancer.setFont(new Font("Arial", Font.BOLD, 24));
        boutonLancer.setBackground(Color.WHITE);
        boutonLancer.setForeground(Color.BLACK);
        boutonLancer.setBounds((this.panelwidht - 200) / 2, 350, 200, 50);
        this.add(boutonLancer);

        boutonLancer.addActionListener(e -> {
            this.nb_case = Integer.parseInt(input1.getText());
            this.nb_joueur = Integer.parseInt(input2.getText());
            this.plateau = new Gameboard(this.nb_case, streets, tss);  // Vérifie l'initialisation de `streets`
            this.l_joueur_partie = new ArrayList<Player>();
            this.num_tour = 1;
            this.j_en_cours = 0;

            choix_pseudo(1);
        });

        input1.addActionListener(e -> {
            input2.requestFocusInWindow();
        });

        input2.addActionListener(e -> {
            this.nb_case = Integer.parseInt(input1.getText());
            this.nb_joueur = Integer.parseInt(input2.getText());
            this.plateau = new Gameboard(this.nb_case, streets, tss);  // Vérifie l'initialisation de `streets`
            this.l_joueur_partie = new ArrayList<Player>();
            this.num_tour = 1;
            this.j_en_cours = 0;
            choix_pseudo(1);
        });

    }
    
    public void choix_pseudo(int i) {
    	if(i <= this.nb_joueur) {
    		clear_panel();
        	// Titre du jeu
            JLabel titre = new JLabel("TOURSPOLY", SwingConstants.CENTER);
            titre.setForeground(Color.black);
            titre.setFont(new Font("Arial", Font.BOLD, 36));
            titre.setBounds((this.panelwidht - 400) / 2, 50, 400, 50);
            this.add(titre);

            // Label pour le pseudo
            JLabel psd = new JLabel("Pseudo " + i + " :", SwingConstants.CENTER);
            psd.setForeground(Color.black);
            psd.setFont(new Font("Arial", Font.PLAIN, 18));
            psd.setBounds(this.panelwidht / 2 - 400, 150, 100, 50);
            this.add(psd);

            // Champ de texte pour le pseudo
            JTextField input1 = new JTextField();
            input1.setFont(new Font("Arial", Font.PLAIN, 18));
            input1.setHorizontalAlignment(JTextField.CENTER);
            input1.setBounds((this.panelwidht - 400) / 2, 150, 400, 40);
            this.add(input1);

            // Bouton pour valider le pseudo
            JButton valider = new JButton("Valider");
            valider.setFont(new Font("Arial", Font.BOLD, 24));
            valider.setBackground(Color.WHITE);
            valider.setForeground(Color.BLACK);
            valider.setBounds((this.panelwidht - 200) / 2, 350, 200, 50);
            this.add(valider);
	        
	        
	        int joueurIndex = i - 1;
	        valider.addActionListener(e -> {
	            String pseudo = input1.getText();
	            this.l_joueur_partie.add(new Player(pseudo));
	            this.l_joueur_partie.get(joueurIndex).setPion(pions[joueurIndex]);
				this.plateau.getPlt().get(0).getL_joueur().add(this.l_joueur_partie.get(joueurIndex));
				choix_pseudo(i + 1);
	        });
	        
	        input1.addActionListener(e -> {
                String pseudo = input1.getText();
                this.l_joueur_partie.add(new Player(pseudo));
                this.l_joueur_partie.get(joueurIndex).setPion(pions[joueurIndex]);
                this.plateau.getPlt().get(0).getL_joueur().add(this.l_joueur_partie.get(joueurIndex));
                choix_pseudo(i + 1);
            });

            input1.requestFocusInWindow();
	  
        }
    	else {
    		this.start = 1;
    		clear_panel();
    		this.startgamethread();  // lance le jeu
    	}
    }
        
    public void end() {
    	 // Titre du jeu
        JLabel titre = new JLabel("fin", SwingConstants.CENTER);
        titre.setForeground(Color.black);
        titre.setFont(new Font("Arial", Font.BOLD, 36));
        titre.setBounds((this.panelwidht) / 2 - 200, 50, 400, 50); // centré
        this.add(titre);
    }

    static Street[] streets = {    
            // Marron
            new Street("Georges-Courteline", 300, new int[] {2, 10, 30, 90, 160, 250}, 50, new Color(139, 69, 19)),
            new Street("Grand-Marché", 320, new int[] {4, 20, 60, 180, 320, 450}, 50, new Color(139, 69, 19)),

            // Bleu clair
            new Street("Blanqui", 330, new int[] {8, 40, 100, 300, 450, 600}, 50, new Color(173, 216, 230)),
            new Street("Nationale", 400, new int[] {10, 50, 150, 450, 600, 750}, 50, new Color(173, 216, 230)),
            new Street("de la Scellerie", 360, new int[] {9, 45, 130, 390, 550, 700}, 50, new Color(173, 216, 230)),

            // Rose
            new Street("des Halles", 370, new int[] {12, 60, 180, 500, 700, 900}, 100, new Color(255, 105, 180)),
            new Street("de Bordeaux", 340, new int[] {11, 55, 160, 480, 670, 880}, 100, new Color(255, 105, 180)),
            new Street("Ambroise Croizat", 250, new int[] {8, 40, 120, 360, 500, 650}, 100, new Color(255, 105, 180)),
            new Street("Anatole France", 230, new int[] {7, 35, 100, 300, 420, 550}, 100, new Color(255, 105, 180)),

            // Orange
            new Street("André Anguille", 220, new int[] {6, 30, 90, 270, 400, 550}, 100, new Color(255, 165, 0)),
            new Street("André Cottard", 240, new int[] {7, 35, 105, 315, 450, 600}, 100, new Color(255, 165, 0)),
            new Street("André Foussier", 210, new int[] {6, 30, 90, 270, 400, 550}, 100, new Color(255, 165, 0)),
            new Street("André Marteau", 270, new int[] {8, 40, 120, 360, 510, 680}, 100, new Color(255, 165, 0)),
            new Street("André Theuriet", 260, new int[] {9, 45, 130, 390, 550, 750}, 100, new Color(255, 165, 0)),

            // Rouge
            new Street("Jeanne d'Arc", 200, new int[] {5, 25, 75, 225, 350, 500}, 150, new Color(255, 0, 0)),
            new Street("Victor Hugo", 190, new int[] {5, 25, 75, 225, 350, 500}, 150, new Color(255, 0, 0)),
            new Street("Dames Blanches", 210, new int[] {6, 30, 90, 270, 420, 600}, 150, new Color(255, 0, 0)),
            new Street("Général de Gaulle", 220, new int[] {6, 30, 90, 270, 420, 600}, 150, new Color(255, 0, 0)),
            new Street("Pasteur", 230, new int[] {7, 35, 100, 300, 460, 640}, 150, new Color(255, 0, 0)),
            new Street("des Écoles", 240, new int[] {7, 35, 105, 315, 450, 600}, 150, new Color(255, 0, 0)),

            // Jaune
            new Street("de la Loire", 250, new int[] {8, 40, 120, 360, 500, 700}, 150, new Color(255, 255, 0)),
            new Street("des Acacias", 260, new int[] {9, 45, 130, 390, 550, 750}, 150, new Color(255, 255, 0)),
            new Street("des Lilas", 270, new int[] {9, 45, 135, 400, 570, 780}, 150, new Color(255, 255, 0)),
            new Street("des Roses", 280, new int[] {10, 50, 150, 450, 640, 850}, 150, new Color(255, 255, 0)),

            // Vert
            new Street("chez papa", 200, new int[] {6, 30, 90, 270, 400, 550}, 200, new Color(0, 128, 0)),
            new Street("chez maman", 190, new int[] {6, 30, 90, 270, 400, 550}, 200, new Color(0, 128, 0)),
            new Street("la none", 210, new int[] {7, 35, 100, 300, 420, 550}, 200, new Color(0, 128, 0)),
            new Street("dbz", 220, new int[] {8, 40, 120, 360, 510, 680}, 200, new Color(0, 128, 0)),
            new Street("OP", 230, new int[] {9, 45, 130, 390, 550, 750}, 200, new Color(0, 128, 0)),
            
            new Street("azi", 200, new int[] {6, 30, 90, 270, 400, 550}, 200, new Color(0, 128, 0)),
            new Street("chehhh", 190, new int[] {6, 30, 90, 270, 400, 550}, 200, new Color(0, 128, 0)),
            new Street("partout", 210, new int[] {7, 35, 100, 300, 420, 550}, 200, new Color(0, 128, 0)),

            // Bleu foncé
            new Street("fairy", 220, new int[] {10, 50, 150, 450, 640, 850}, 200, new Color(0, 0, 255)),
            new Street("ok", 230, new int[] {10, 50, 150, 450, 640, 850}, 200, new Color(0, 0, 255)),
            new Street("ash", 200, new int[] {8, 40, 120, 360, 510, 680}, 200, new Color(0, 0, 255)),
            new Street("zofia", 190, new int[] {7, 35, 105, 315, 450, 600}, 200, new Color(0, 0, 255)),
            new Street("merlish", 230, new int[] {10, 50, 150, 450, 640, 850}, 200, new Color(0, 0, 255)),
            new Street("castle", 200, new int[] {8, 40, 120, 360, 510, 680}, 200, new Color(0, 0, 255)),
            new Street("intef", 190, new int[] {7, 35, 105, 315, 450, 600}, 200, new Color(0, 0, 255)),
            new Street("merlish", 230, new int[] {10, 50, 150, 450, 640, 850}, 200, new Color(0, 0, 255)),
            new Street("castle", 200, new int[] {8, 40, 120, 360, 510, 680}, 200, new Color(0, 0, 255)),
            new Street("intef", 190, new int[] {7, 35, 105, 315, 450, 600}, 200, new Color(0, 0, 255))
            
            
        };
     
    
    public <T> T[] to_tab(List<T> l, Class<T> clazz) {
        // Crée un tableau générique en utilisant Array.newInstance
        T[] tab = (T[]) Array.newInstance(clazz, l.size());

        for (int i = 0; i < l.size(); i++) {
            tab[i] = l.get(i); // Copie les éléments de la liste dans le tableau
        }

        return tab; // Retourne le tableau
    }

    TrainStationDAO tsdao = new TrainStationDAO();
    //TrainStation[] tss = to_tab(tsdao.init_garelts(), TrainStation.class);
    
   
    
    /*
    TrainStation[] tss = {
        new TrainStation("Gare SPDC"),
        new TrainStation("Gare Tours"),
        new TrainStation("Gare Routiere"),
        new TrainStation("Gare wsh")
    };*/
    
    ImageIcon [] faces = {
            new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\face1.png"),
            new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\face2.png"),
            new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\face3.png"),
            new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\face4.png"),
            new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\face5.png"),
            new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\face6.png"),
    };
    
    ImageIcon [] pions = {
    		new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\pion-rose.png"),
    		new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\pion-orange.png"),
    		new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\pion-noir.png"),
    		new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\pion-bleu.png"),
    		new ImageIcon("C:\\Users\\Sofiane\\Documents\\ENV_JAVA\\tourspoly\\src\\assets\\pion-rouge.png") 
    };
       
}

