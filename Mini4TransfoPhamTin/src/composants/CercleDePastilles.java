package composants;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

import javax.swing.JPanel;

/**
 * Ce composant dessine un carrre et des pastilles dessinees en cercle.
 * 
 * @author Tin Pham
 */

public class CercleDePastilles extends JPanel {
	/** numero d'identification pour la serialisation **/
	private static final long serialVersionUID = 1L;
	/** rayon des petites pastilles, en pixels **/
	private final double RAYON_PASTILLE = 9;  		
	/** rayon du grand cercle sur lequel sont disposees les pastilles **/
	private final double RAYON_GROS_CERCLE = 80;   	
	/** nombre de pastilles a dessiner **/
	private final int NB_PASTILLES = 20;   	
	/** la transparence ira de 0 à 255 **/
	private final int MAX_TRANSPARENCE = 255;
	
	/**
	 *  Creation du composant
	 */
	public CercleDePastilles() {
		setBackground(Color.cyan);
	}

	/**
	 * Dessiner le contenu du composant
	 * @param g Le contexte graphique du composant
	 */
	@Override
	public void paintComponent(Graphics g) {
		Ellipse2D.Double pastille, pastilleDuCentre;
		double coinXPastille, coinYPastille;
		int transparence;
		
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		double centreComposantX = getWidth()/2.0;
		double centreComponsantY= getHeight()/2.0;
		
		//on dessine le point rouge bien au centre
		coinXPastille = centreComposantX - RAYON_PASTILLE;
		coinYPastille = centreComponsantY - RAYON_PASTILLE;
		pastilleDuCentre  = new Ellipse2D.Double( coinXPastille, coinYPastille , RAYON_PASTILLE*2, RAYON_PASTILLE*2);
		
		g2d.setColor(Color.black);
		g2d.fill(pastilleDuCentre);
		
		//on dessine un carre dont le cote egale deux fois le rayon du gros cercle
		Rectangle2D.Double carre = new Rectangle2D.Double(centreComposantX-RAYON_GROS_CERCLE, centreComponsantY-RAYON_GROS_CERCLE, RAYON_GROS_CERCLE*2, RAYON_GROS_CERCLE*2 );
		g2d.draw(carre);
		
		//coin de la petite pastille 
		coinXPastille = centreComposantX  + RAYON_GROS_CERCLE - RAYON_PASTILLE;
		pastille = new Ellipse2D.Double(coinXPastille, coinYPastille, RAYON_PASTILLE*2, RAYON_PASTILLE*2);
		
		transparence = MAX_TRANSPARENCE;
		
		for(int i = 0; i < NB_PASTILLES; i++) {
			g2d.rotate(2*Math.PI/NB_PASTILLES, centreComposantX, centreComponsantY);
			g2d.setColor( new Color(255, 30, 255, transparence-(MAX_TRANSPARENCE/NB_PASTILLES)*i) );
			g2d.fill(pastille);
			
		}
			
		//g2d.fill(pastille);
			
		
	}//fin paintComponent
	

}//fin classe
