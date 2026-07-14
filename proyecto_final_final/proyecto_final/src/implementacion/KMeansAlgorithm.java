package implementacion;

import interfas.DataPreprocessing;
import interfas.Vectorization;
import interfas.Toprint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

/** Clase KMeansAlgorithm
 * 
 * El algoritmo k-means es un método de agrupamiento que divide un conjunto de datos
 * en k grupos basados en caracteristicas similares. Funciona iterativamente asignando puntos de 
 * datos a los grupos más cercanos (centros) y luego recalculando los centros de esos grupos.
 * 
 * Este codigo es un tipo de algoritmo K-menas de palabras, que ademas da limpieza al texto y tokeniza
 * 
 * Pasos a seguir:
 * 1.-(Preprocesamiento de datos)
 *       Limpieza del texto y tokenización
 * 2.- Representación de palabras
 *       Vectorización de los tokens (método TF-IDF)
 * 3.- Elección del clustering
 * 		 K-means (No jerarquico)
 * 4.- Determinación de clusters (k)
 * 5.- Acomodamiento de los clusters al inicio
 * 6.- Tomar la medida de la distancia de los clustering con los vectores
 *      distancia euclidiana
 * 7.- reacomodamiento de los cluster hasta que sean estables.
 * 
 * 
 * @author Leonardo Daniel Hernandez García
 * @author Miguel Juan Aguirre Coronado
 * @author Ismale Tena
 */

public class KMeansAlgorithm implements DataPreprocessing, Vectorization, Toprint {
	
	// Atributos de la clase:
	private List<double[]> centroids;
    private List<double[]> finalCentroids;
    private List<List<double[]>> clusters;
    private List<String> inputData;
    private int k;
    // Constructor de la clase:
    public KMeansAlgorithm(List<String> inputData, int k) {
        if (inputData == null || inputData.isEmpty()) {
            throw new IllegalArgumentException("Los datos de entrada no pueden estar vacíos");
        }
        this.inputData = inputData;
        this.k = k;
        this.centroids = new ArrayList<>();
        this.finalCentroids = new ArrayList<>();
        this.clusters = new ArrayList<>();
    }
    // Sobreescritura de los métodos de la interfaz DataProcessing:
    @Override
 // Método para limpiar el texto quitando caracteres especiales y acentos:
    public String cleanData(String text) {
    	// Reemplazar caracteres con tilde por sus equivalentes sin tilde
    	text = text.replaceAll("[áÁ]", "a")
                   .replaceAll("[éÉ]", "e")
                   .replaceAll("[íÍ]", "i")
                   .replaceAll("[óÓ]", "o")
                   .replaceAll("[úÚ]", "u");
    	// Eliminar números, caracteres especiales y convertir a minúsculas
        return text.replaceAll("[^a-zA-Z\\s]", "")
                   .toLowerCase()
                   .trim();
    }

    @Override
    // Método para tokenizar
    public List<String> tokenize(String text) {
    	// Implementación de tokenización (dividir el texto en palabras)
        String[] tokensArray = text.split("\\s+");
        List<String> tokens = new ArrayList<>();
        for (String token : tokensArray) {
            tokens.add(token);
        }
        return tokens;
    }
    // Método para elimnar las stopwords 
    @Override
    // Implementación de eliminación de stopwords (palabras comunes sin mucho significado)
    public List<String> removeStopwords(List<String> tokens) {
        List<String> cleanTokens = new ArrayList<>();
        // Lista de stopwords en Ingles
        List<String> stopwords = Arrays.asList("i", "me", "my", "myself", "we", "our", "ours", "ourselves", "you", "your", "yours", "yourself", "yourselves", "he", "him", "his", "himself", "she", "her", "hers", "herself", "it", "its", "itself", "they", "them", "their", "theirs", "themselves", "what", "which", "who", "whom", "this", "that", "these", "those", "am", "is", "are", "was", "were", "be", "been", "being", "have", "has", "had", "having", "do", "does", "did", "doing", "a", "an", "the", "and", "but", "if", "or", "because", "as", "until", "while", "of", "at", "by", "for", "with", "about", "against", "between", "into", "through", "during", "before", "after", "above", "below", "to", "from", "up", "down", "in", "out", "on", "off", "over", "under", "again", "further", "then", "once", "here", "there", "when", "where", "why", "how", "all", "any", "both", "each", "few", "more", "most", "other", "some", "such", "no", "nor", "not", "only", "own", "same", "so", "than", "too", "very", "s", "t", "can", "will", "just", "don", "should", "now");
        // Eliminación de stopwords
        for (String token : tokens) {
            if (!stopwords.contains(token)) {
                cleanTokens.add(token);
            }
        }

        return cleanTokens;
    }
    // Sobreescritura de los métodos la interfaz Vectorization:
    // Método para vectorizar los tokens
    // Para vectorizar utiliza TF-IDF (Frecuencia de términos-frecuencia inversa de documento)
    // Formula:
    @Override
    public List<double[]> vectorize(List<String> inputData) {
        List<List<String>> tokenizedData = new ArrayList<>();
        for (String document : inputData) {
            List<String> tokens = removeStopwords(tokenize(cleanData(document))); 
            tokenizedData.add(tokens);
        }
        // Implementación del método TF-IDF para vectorización
        Map<String, Integer> wordFrequency = new HashMap<>(); 
        for (List<String> tokens : tokenizedData) {
            Set<String> uniqueTokens = new HashSet<>(tokens); // Eliminar duplicados
            // Calcular la frecuencia de la palabra en el documento actual
            for (String token : uniqueTokens) {
                int docCount = Collections.frequency(tokens, token);
                wordFrequency.put(token, wordFrequency.getOrDefault(token, 0) + docCount);
            }
        }

        List<double[]> vectors = new ArrayList<>();
        int totalDocs = inputData.size(); // Total de documentos
        for (List<String> tokens : tokenizedData) {
            double[] vector = new double[wordFrequency.size()]; // Vector para el documento actual
            int index = 0;
            for (String token : wordFrequency.keySet()) {
                double tf = (double) Collections.frequency(tokens, token) / tokens.size();
                double idf = Math.log((double) totalDocs / (wordFrequency.getOrDefault(token, 0) + 1)) + 1;
                double tfidf = tf * idf;
                vector[index++] = tfidf; // Asignar valor TF-IDF al vector en la posición correspondiente
            }
            vectors.add(vector);
        }

        return vectors;
    }
    
    
    // Métodos: 
    
 // Método para el algoritmo K-Means
    public Map<String, Object> fit(int maxIterations) {
    	// Seleccionar al azar K puntos como centroides iniciales
    	initializeCentroids();

        int iteration = 0;
        boolean converged = false;
        // Iterar hasta que los centroides converjan o se alcance el número máximo de iteraciones
        while (!converged && iteration < maxIterations) {
            iterateKMeans();
            iteration++;
        // Comprobar si los centroides han convergido
            converged = checkConvergence();
        }

        Map<String, Object> result = new HashMap<>();
        return result;
    }
    
    // Método para inicializar centroides (inicialmente son al azar)
    private void initializeCentroids() {
        Random random = new Random();
        List<double[]> vectors = vectorize(inputData);
        Set<Integer> centroidIndices = new HashSet<>();
        while (centroidIndices.size() < k) {
            int index = random.nextInt(vectors.size());
            if (!centroidIndices.contains(index)) {
                centroidIndices.add(index);
            }
        }
        for (int index : centroidIndices) {
            centroids.add(vectors.get(index));
        }
    }
    // Método para iterar el algoritmo K-Means
    private void iterateKMeans() {
        clusters.clear();
        for (int i = 0; i < k; i++) {
            clusters.add(new ArrayList<>());
        }

        for (String dataPoint : inputData) {
            double[] vector = getVector(dataPoint);
            int closestCentroidIndex = getClosestCentroidIndex(vector);
            clusters.get(closestCentroidIndex).add(vector); // Aquí se actualizan los clusters
        }

        List<double[]> newCentroids = new ArrayList<>();
        for (List<double[]> cluster : clusters) {
            if (!cluster.isEmpty()) { // Asegúrate de que el cluster no esté vacío antes de calcular el nuevo centroide
                double[] centroid = calculateCentroid(cluster);
                newCentroids.add(centroid);
            }
        }

        finalCentroids = newCentroids; // Actualiza los centroides finales con los nuevos valores calculados
    }
    
    // Método para ver si convergieron los centroides ( busca que los centroides dejen de cambiar
    // de posición, es decir que sean estables).
    private boolean checkConvergence() {
        double tolerance = 0.0001; // Tolerancia para la convergencia
     // Compara los centroides actuales con los nuevos centroides
        for (int i = 0; i < centroids.size(); i++) {
            double[] currentCentroid = centroids.get(i);
            double[] newCentroid = calculateCentroid(clusters.get(i));

            // Calcula la distancia entre los centroides
            double distance = calculateDistance(currentCentroid, newCentroid);

            // Si la distancia es mayor que la tolerancia, los centroides no han convergido
            if (distance > tolerance) {
                return false;
            }
        }
        return true;  // Todos los centroides han convergido
    }
 // Método para calcular la distancia euclidiana entre dos vectores númericos 
    // en un espacio n-dimensinal.
    private double calculateDistance(double[] vector1, double[] vector2) {
        if (vector1.length == 0 || vector2.length == 0) {
            return Double.MAX_VALUE;
        }

        double sum = 0.0;
        int minLength = Math.min(vector1.length, vector2.length);
        for (int i = 0; i < minLength; i++) {
            sum += Math.pow(vector1[i] - vector2[i], 2);
        }
        return Math.sqrt(sum);
    }
    // Método para calcula el centroide de un cluster, que es el punto promedio 
    // de todos los vectores en ese cluster.
    private double[] calculateCentroid(List<double[]> cluster) {
        if (cluster.isEmpty()) { // Manejar el caso en que la lista cluster esté vacía
            return new double[0];
        }

        int dimensions = cluster.get(0).length;
        double[] centroid = new double[dimensions];

        for (int i = 0; i < dimensions; i++) {
            double sum = 0.0;
            int count = 0; // Contador para evitar divisiones por cero

            for (double[] vector : cluster) {
                if (vector.length > i) { // Asegura que el vector tenga la dimensión actual
                    sum += vector[i];
                    count++; // Incrementa el contador solo si el vector tiene la dimensión actual
                }
            }

            if (count != 0) {
                centroid[i] = sum / count; // Calcula el promedio solo si se encontraron vectores con la dimensión actual
            }
        }

        return centroid;
    }
    // Getters:
    // Devuelve los clusters
    public List<List<double[]>> getClusters() {
        return clusters;
    }
    //devuelve la Data
    public List<String> getInputData() {
        return inputData;
    }
    // Devuelve k
    public int getK() {
        return k;
    }
    //Devuelve los centroides iniciales
    public List<double[]> getCentroids() {
        return centroids;
    }
    // Devuelve los centroides finales
    public List<double[]> getFinalCentroids() {
        return finalCentroids;
    }
    // Devuelve un vector en especifico de la lista de vectores
    public double[] getVector(String dataPoint) {
        List<String> tokens = removeStopwords(tokenize(cleanData(dataPoint)));
        List<double[]> vectors = vectorize(tokens);
        return vectors.get(0);
    }

    public int getClosestCentroidIndex(double[] vector) {
        int closestIndex = 0;
        double minDistance = Double.MAX_VALUE;
        for (int i = 0; i < centroids.size(); i++) {
            double distance = calculateDistance(vector, centroids.get(i));
            if (distance < minDistance) {
                minDistance = distance;
                closestIndex = i;
            }
        }
        return closestIndex;
    }
    // Devuelve el indice del documento 
    public int getDocumentIndex(double[] vector) {
        for (int i = 0; i < inputData.size(); i++) {
            double[] docVector = getVector(inputData.get(i));
            if (Arrays.equals(docVector, vector)) {
                return i;
            }
        }
        return -1;
    }
    // Sobreescritura del método toString para mostrar los resultados:
    @Override
    public String toString() {
    	StringBuilder sb = new StringBuilder();
        sb.append("Centroides iniciales:\n");
        for (int i = 0; i < centroids.size(); i++) {
            sb.append("Centroide ").append(i).append(": ");
            double[] cent = centroids.get(i);
            boolean firstNonZero = true;
            for (int j = 0; j < cent.length; j++) {
                if (cent[j] != 0.0) {
                    if (!firstNonZero) {
                        sb.append(", ");
                    } else {
                        firstNonZero = false;
                    }
                    sb.append("indice: ").append(j).append(" Valor: ").append(cent[j]);
                }
            }
            sb.append("\n");
        }
        sb.append("Centroides finales :\n");
        for (int i = 0; i < finalCentroids.size(); i++) {
            sb.append("Centroide ").append(i).append(": ");//.append(Arrays.toString(finalCentroids.get(i))).append("\n");
            double [] cent = finalCentroids.get(i);
            for (int j = 0; j < cent.length; j++) {
            	if (cent[j] != 0.0) {
            		sb.append("indice: "+j + " Valor: "+ cent[j]);
            		break;
            	}
            }
            sb.append("\n");
        }
        sb.append("Clusters resultantes:\n");
        for (int i = 0; i < clusters.size(); i++) {
            sb.append("Cluster ").append(i).append(": ").append(clusters.get(i).size()).append(" elementos\n");
            sb.append("Documentos en este cluster: ");
            List<double[]> cluster = clusters.get(i);
            for (int j = 0; j < cluster.size(); j++) {
                int documentIndex = getDocumentIndex(cluster.get(j));
                sb.append("file").append(documentIndex); // Imprime el nombre de la variable que contiene el documento
                if (j < cluster.size() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}