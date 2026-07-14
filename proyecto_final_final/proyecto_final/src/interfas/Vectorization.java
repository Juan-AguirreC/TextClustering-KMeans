package interfas;

import java.util.List;

public interface Vectorization {

	   /**
     * Vectoriza una lista de palabras (tokens).
     * @param tokens La lista de palabras a vectorizar.
     * @return Una lista de vectores de características numéricas.
     */
    List<double[]> vectorize(List<String> tokens);
}