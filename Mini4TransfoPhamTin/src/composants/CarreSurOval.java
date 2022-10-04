package composants;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import javax.swing.JPanel;

/**
 * Ce composant dessine un carre sur un oval, en utilisant une rotation.
 * 
 * @author Tin Pham
 * 
 */

public class CarreSurOval extends JPanel {
	/** numero d'identification pour la serialisation **/
	private static final long serialVersionUID = 1L;
	/** diametre horizontal de l'oval en pixels **/
	private final double DIAM_HORIZ= 80;
	/** diametre vertical  de l'oval en pixels **/
	private final double DIAM_VERT = 150;
	/** cote du carre en pixels **/
	private final double COTE_CARRE = 40; 
	/** angle de rotation pour l'oval en degres**/
	private final double ROTATION = 22;

	/**
	 *  Creation du composant
	 */
	public CarreSurOval() {
		setBackground(Color.white);
	}

	/**
	 * Dessiner le contenu du composant
	 * @param g Le contexte graphique du composant
	 */
	@Override
	public void paintComponent(Graphics g) {
		Ellipse2D.Double oval;
		Rectangle2D.Double carre;
		double posX, posY;

		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;

		
		g2d.setColor( Color.magenta);
		posX = getWidth()/2.0-DIAM_HORIZ/2;
		posY = getHeight()/2-DIAM_VERT /2;
		oval = new Ellipse2D.Double (posX, posY, DIAM_HORIZ, DIAM_VERT );
		AffineTransform mat = g2d.getTransform();
		g2d.rotate(Math.toRadians(ROTATION), getWidth()/2, getHeight()/2);
		g2d.fill(oval);

		g2d.setColor(Color.yellow);
		posX = getWidth()/2.0-COTE_CARRE/2;
		posY = getHeight()/2.0-COTE_CARRE/2;
		carre = new Rectangle2D.Double( posX,  posY,  COTE_CARRE, COTE_CARRE);
		g2d.setTransform(mat);
		//g2d.rotate(Math.toRadians(-ROTATION), getWidth()/2, getHeight()/2);
		g2d.fill(carre);	

	}//fin paintComponent


}//fin classe
