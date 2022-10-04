package composants;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

/**
 * Ce composant dessine un carré pouvant être remise à l'échelle.
 * 
 * @author Tin Pham
 * 
 */
public class CarreFlexible extends JPanel {
	/** numero d'identification pour la serialisation **/
	private static final long serialVersionUID = 1L;
	/** taille des cotés du carré **/
	private final double COTE_CARRE = 55;
	/** initialisation de la variable carré **/
	private Rectangle2D.Double carre;
	/** facteur pour le changement de taille du carré **/
	private int facteur = 1;

	/**
	 * Constructeur qui initialise le carré et le fond.
	 */
	public CarreFlexible() {
		setBackground(Color.blue);
		carre = new Rectangle2D.Double( 0,  0,  COTE_CARRE, COTE_CARRE);
	}

	/**
	 * Dessiner le contenu du composant
	 * @param g Le contexte graphique du composant
	 */
	@Override
	public void paintComponent(Graphics g) {	
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		
		g2d.setColor(Color.green);
		g2d.scale(facteur, facteur);
		g2d.fill(carre);	
	
	}//fin paintComponent
	
	/**
	 * Méthode qui change la taille du carré en fonction du facteur
	 * @param facteur
	 */
	public void setTaille(int facteur) {
		this.facteur = facteur;
		repaint();
	}
	

}//fin classe
