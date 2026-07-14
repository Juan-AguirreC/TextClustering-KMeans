package implementacion;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


/** Clase TextFileReader:
 * 
 * Permite leer archivos .txt para conseguir datos para el algoritmo
 * 
 * @author Leonardo Daniel Hernandez García
 * @author Miguel Aguirre
 * @author Ismale Tena
 */
public class TextFileReader {
    // Atributos de la clase:
	private List<String> inputData;
	// Constructor de la clase:
    public TextFileReader(String filename) {
        this.inputData = readTextFile(filename);
    }
    // Métodod para leer los archivos y agregarlos a una lista.
    private List<String> readTextFile(String filename) {
        List<String> lines = new ArrayList<>();
        try {
            lines = Files.readAllLines(Paths.get(filename));
        } catch (IOException e) { // Error por si no se puede leer el archivo
            System.err.println("Error al leer el archivo: " + e.getMessage());
        }
        return lines;
    }
    // Getters:
    // Devuelve la Data
    public List<String> getInputData() {
        return inputData;
    }
    // Devuelve la data dado un indice
    public String getSingleData(int indice) {
    	return inputData.get(indice);
    }
}