package works;

import java.awt.Button;
import java.awt.Color;
import javax.swing.JPanel;

public class MyPanel extends JPanel{
	
	public MyPanel() { //Creamos el constructor para el/los paneles que usaremos para personalizarlos
		setBackground(new Color(255, 239, 182));
		Button button = new Button("Hazme Click");
		button.setSize(100, 100);
		button.setBackground(new Color(200, 200, 180));
		/*
		 * add(Component c) se añade el componente a la ventana
		 * setBackgrond(new Color(210, 165, 35))
		 */
	}
	
	
}
