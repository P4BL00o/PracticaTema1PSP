package ProyectoTema1;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.util.ArrayList;

public class Controlador {

	private Vista vista;
	private Modelo modelo;

	public Controlador(Vista vista, Modelo modelo) {
		this.vista = vista;
		this.modelo = modelo;

		// Acción del botón "Buscar"
		vista.btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//Se obtiene el campo y elimina si tiene algun espacio y se añade el punto 
				String extension = vista.textField.getText().trim();
				if (!extension.startsWith(".")) {
					extension = "." + extension;
				}
				//Busca los archivos con esa extension 
				ArrayList<String> resultados = modelo.buscarFicheros(extension);
				
				
				//Borra el contenido anterior y recorre la lista y las separa por saltos de linea 
				vista.textArea.setText("");
				for (String ruta : resultados) {
					vista.textArea.append(ruta + "\n");
				}
				
			}
		});

		// Doble clic en el área de texto para ejecutar .exe
		vista.textArea.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					try {
						//Detecta la linea a la que se le hizo clic y calcula el inicio y fin de la linea 
						int pos = vista.textArea.viewToModel2D(e.getPoint());
						int inicio = vista.textArea.getText().lastIndexOf("\n", pos - 1) + 1;
						int fin = vista.textArea.getText().indexOf("\n", pos);
						if (fin == -1) fin = vista.textArea.getText().length();
						//Extrae la ruta del archivo seleccionado 
						String ruta = vista.textArea.getText().substring(inicio, fin);
						System.out.println(ruta);
						//Ejecuta el Archivo 
							Process proceso = new ProcessBuilder("cmd.exe","/c","start \"\" \"" + ruta + "\"").start();
						
					} catch (IOException ex) {
						ex.printStackTrace();
					}
				}
			}
		});
	}
}
