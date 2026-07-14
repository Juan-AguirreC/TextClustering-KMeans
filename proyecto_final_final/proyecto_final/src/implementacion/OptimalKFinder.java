package implementacion;

import java.util.List;

import interfas.Toprint;

/** Clase OptimalKFinder
 * Encuentra el número optimo de clusters (K) usando el método del codo:
 * se busca encontrar el punto en el que la adición de otro cluster no proporcione
 * mucha mejoría en la varianza.
 * 
 * Pasos a seguir:
 * 1.-Ejecutar K-Means para diferentes valores de K
 * 2.- Calcular la distorsión.
 * 3.- Encontrar el codo (el nivel donde la varianza no baja significativamente)
 * 4.- Escojer el número óptimo de clusters.
 * 
 * Varianza : desviación de los valores medios.
 * 
 * @author Leonardo Daniel Hernandez García
 * @author Miguel Aguirre
 * @author Ismale Tena
 */


public class OptimalKFinder implements Toprint {
		//Atributos de la clase:
	 	private KMeansAlgorithm kMeansAlgorithm;
	 	private int optimalK;
	    private double[] distortions;
	    // Constructor de la clase: 
	    public OptimalKFinder(KMeansAlgorithm kMeansAlgorithm) {
	        this.kMeansAlgorithm = kMeansAlgorithm;
	    }
	    // Métodos: 
	    // Devuelve la K óptima despues de varias iteraciones con distintas k.
	    public int findOptimalK(List<String> inputData, int maxK, int maxIterations) {
	        distortions = new double[maxK];
	        for (int k = 1; k <= maxK; k++) {
	            // Creamos una nueva instancia de KMeansAlgorithm en cada iteración con el número de clusters k
	            KMeansAlgorithm kMeansAlgorithmIteration = new KMeansAlgorithm(inputData, k);
	            // Ajustamos el algoritmo KMeansAlgorithm con el número máximo de iteraciones especificado
	            kMeansAlgorithmIteration.fit(maxIterations);
	            // Obtenemos los centroides finales y los clusters resultantes
	            List<double[]> centroids = kMeansAlgorithmIteration.getFinalCentroids();
	            List<List<double[]>> clusters = kMeansAlgorithmIteration.getClusters();	        
	            double totalDistortion = calculateDistortion(clusters, centroids);
	            distortions[k - 1] = totalDistortion;
	        }
	        optimalK = findElbowPoint();
	        return optimalK;
	    }
	    // Calcula la Distorsión por medio de las distancias de los clusters:
	    private double calculateDistortion(List<List<double[]>> clusters, List<double[]> centroids) {
	        double distortion = 0.0;

	        // Asegúrate de que haya al menos un cluster y un centroide
	        if (clusters.isEmpty() || centroids.isEmpty()) {
	            throw new IllegalArgumentException("Las listas de clusters y centroides no pueden estar vacías");
	        }

	        // Suma las distorsiones de cada cluster
	        for (int i = 0; i < clusters.size(); i++) {
	            List<double[]> cluster = clusters.get(i);

	            // Si el cluster está vacío, pasa al siguiente cluster
	            if (cluster.isEmpty()) {
	                continue;
	            }

	            double[] centroid = i < centroids.size() ? centroids.get(i) : centroids.get(0); // Usa el primer centroide si el índice está fuera del rango
	            for (double[] vector : cluster) {
	                distortion += calculateDistance(vector, centroid);
	            }
	        }

	        return distortion;
	    }
	    // Calcula la distancia de los clusters
	    private double calculateDistance(double[] vector1, double[] vector2) {
	        double sum = 0.0;
	        int minLength = Math.min(vector1.length, vector2.length);
	        for (int i = 0; i < minLength; i++) {
	            sum += Math.pow(vector1[i] - vector2[i], 2);
	        }
	        return Math.sqrt(sum);
	    }
	    // Calcula la distancia óptima:
	    private int findElbowPoint() {
	        int optimalK = 1;
	        double maxChange = Double.MIN_VALUE;
	        for (int k = 1; k < distortions.length; k++) {
	            double change = distortions[k - 1] - distortions[k];
	            if (change > maxChange) {
	                maxChange = change;
	                optimalK = k + 1;
	            }
	        }
	        return optimalK;
	    }
	    
	    //Getters:
	    public int getOptimalK() {
	        return optimalK;
	    }

	    public double[] getDistortions() {
	        return distortions;
	    }

	    // Sobreescritura del método toString para mostrar los resultados:
	    @Override
	    public String toString() {
	        StringBuilder result = new StringBuilder();
	        result.append("Resultados de OptimalKFinder:\n");
	        for (int k = 0; k < distortions.length; k++) {
	            result.append("k=").append(k + 1).append(", Distorsion=").append(String.format("%.4f", distortions[k])).append("\n");
	        }
	        result.append("Número óptimo de clusters (K): ").append(optimalK);
	        return result.toString();
	    }
	}