package application;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import composants.CarreFlexible;
import composants.CarreSurOval;
import composants.CercleDePastilles;
import javax.swing.JLabel;

/**
 * Cette application permet de tester diverses instructions de transformationss
 * 
 * @author Tin Pham

 */

public class AppTransformations extends JFrame {
	/** numero d'identification pour la serialisation **/
	private static final long serialVersionUID = 1L;
	/** déclaration du panneau de regroupement **/
	private JPanel contentPane;

	/**
	 * Demarrer l'application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppTransformations frame = new AppTransformations();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Creer l'interface de l'application
	 * en y placant des instances des differents composants
	 */
	public AppTransformations() {
		setTitle("Transformations");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 684, 282);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		CarreFlexible carreFlexible = new CarreFlexible();
		carreFlexible.setBounds(476, 11, 184, 168);
		contentPane.add(carreFlexible);
		
		CarreSurOval carreSurOval = new CarreSurOval();
		carreSurOval.setBounds(10, 11, 197, 168);
		contentPane.add(carreSurOval);
		
		CercleDePastilles cercleDePastilles = new CercleDePastilles();
		cercleDePastilles.setBounds(243, 11, 191, 168);
		contentPane.add(cercleDePastilles);
		
		JSpinner spnTaille = new JSpinner();
		spnTaille.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				carreFlexible.setTaille((int) spnTaille.getValue());
				
			}
		});
		spnTaille.setModel(new SpinnerNumberModel(1, 1, 3, 1));
		spnTaille.setBounds(605, 214, 30, 20);
		contentPane.add(spnTaille);
		
		
		JLabel lblFacteur = new JLabel("Facteur :");
		lblFacteur.setBounds(586, 190, 49, 14);
		contentPane.add(lblFacteur);
	}//fin constructeur
}//fin classe
