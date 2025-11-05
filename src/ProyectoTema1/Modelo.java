package ProyectoTema1;


import java.io.File;
import java.util.ArrayList;

public class Modelo
{

	public ArrayList buscarFicheros(String criterio)
	{
		ArrayList resultados = new ArrayList<>();
		File[] unidades = File.listRoots();

		//Recorre la unidad de disco 
		for (File unidad : unidades) {
				buscarRecursivo(unidad, criterio.toLowerCase(), resultados, 0);
			}


		return resultados;
	}

	//Explora todos los archivos , y se podria limitar 
	private void buscarRecursivo(File directorio, String criterio, ArrayList resultados, int nivel)
	{

		//se obtinen todos los archivos y carpetas 
		File[] archivos = directorio.listFiles();
		
		//Recorre archivos y los explora por completo llamandolos de nuevo y si cumple añade la tuta completa 
		if (archivos != null)
		{
			for (File archivo : archivos)
			{
				if (archivo.isDirectory())
				{
					buscarRecursivo(archivo, criterio, resultados, nivel + 1);
				} else {
					String nombre = archivo.getName().toLowerCase();
					if (nombre.equals(criterio) || nombre.endsWith(criterio)) {
						resultados.add(archivo.getAbsolutePath());
					}
				}
			}
		}
	}
}
	