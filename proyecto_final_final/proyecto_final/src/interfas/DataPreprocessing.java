package interfas;

import  java.util.List;
public interface DataPreprocessing {
	 /**
     * Limpia el texto eliminando caracteres especiales, puntuaciones, convirtiendo a minúsculas, etc.
     * @param text El texto a limpiar.
     * @return El texto limpio.
     */
    String cleanData(String text);
   
    
    /**
     * Tokeniza el texto dividiéndolo en palabras individuales.
     * @param text El texto a tokenizar.
     * @return Una lista de palabras (tokens).
     */
    List<String> tokenize(String text);
    
    /**
     * Elimina las stopwords (palabras comunes que no aportan mucho significado) del texto.
     * @param tokens La lista de palabras a procesar.
     * @return Una lista de palabras sin las stopwords.
     */
    List<String> removeStopwords(List<String> tokens);
}