package Prueba_Api;
import java.util.ArrayList;
import java.util.List;

import implementacion.KMeansAlgorithm;
import implementacion.OptimalKFinder;
import implementacion.TextFileReader;

/** Clase Prueba:
 * 
 * Es una clase que permite probar la funcionalidad de la clase KMEans, Optimal y TextFile.
 * 
 * @author Leonardo Daniel Hernandez García
 * @author Miguel Aguirre
 * @author Ismale Tena
 */


public class Prueba {
	 
	public static void main(String[] args) {
		
		// Se leen los arcihvos:
		
		TextFileReader file1 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article0.txt/");
		TextFileReader file2 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article1.txt/");
		TextFileReader file3 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article2.txt/");
		TextFileReader file4 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article3.txt/");
		TextFileReader file5 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article4.txt/");
		TextFileReader file6 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article5.txt/");
		TextFileReader file7 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article6.txt/");
		TextFileReader file8 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article7.txt/");
		TextFileReader file9 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article8.txt/");
		TextFileReader file10 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article9.txt/");
		TextFileReader file11 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article10.txt/");
		TextFileReader file12 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article11.txt/");
		TextFileReader file13 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article12.txt/");
		TextFileReader file14 = new TextFileReader("C://Users//HUAWEI//OneDrive//Documentos//textos//article13.txt/");

		
        // Datos de entrada
        List<String> inputData = new ArrayList<>();
        inputData.add(file1.getSingleData(0));
        inputData.add(file2.getSingleData(0));
        inputData.add(file3.getSingleData(0));
        inputData.add(file4.getSingleData(0));
        inputData.add(file5.getSingleData(0));
        inputData.add(file6.getSingleData(0));
        inputData.add(file7.getSingleData(0));
        inputData.add(file8.getSingleData(0));
        inputData.add(file9.getSingleData(0));
        inputData.add(file10.getSingleData(0));
        inputData.add(file11.getSingleData(0));
        inputData.add(file12.getSingleData(0));
        inputData.add(file13.getSingleData(0));
        inputData.add(file14.getSingleData(0));

        // Parámetros del algoritmo
        int k = 8; // Número de clusters
        int maxIterations = 100; // Número máximo de iteraciones

        // Crear una instancia de KMeansAlgorithm
        KMeansAlgorithm kMeans = new KMeansAlgorithm(inputData, k);

        // Ajustar el modelo
        kMeans.fit(maxIterations);

        // Mostrar los resultados de KMeansAlgorithm
        System.out.println("Resultados de KMeansAlgorithm:");
        System.out.println(kMeans);

        // Crear una instancia de OptimalKFinder
        OptimalKFinder optimalKFinder = new OptimalKFinder(kMeans);

        // Encontrar el número óptimo de clusters
        int maxK = 8; // Número máximo de clusters a considerar
        int optimalK = optimalKFinder.findOptimalK(inputData, maxK, maxIterations);

        // Mostrar los resultados de OptimalKFinder
        System.out.println(optimalKFinder);

    }
}