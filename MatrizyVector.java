
package matrizyvector;

import java.util.Scanner;

public class MatrizyVector {

   
    public static void main(String[] args) {
        
       Scanner sc = new Scanner(System.in);
       
       //Creacion de las matrices     
       
       int tamañoV;
       int tamañoM;

       System.out.println("Ingrese el tamaño del vector");
       tamañoV = sc.nextInt();
      
       System.out.println("Ingrese el tamaño de la matriz cuadratica");
       tamañoM = sc.nextInt();
       
       int [] vector = new int [tamañoV];
       int [] [] matriz = new int [tamañoM][tamañoM];
       
       //Se llena el vector
       
        System.out.println("Ingrese los elementos del vector");
        for (int i = 0; i < vector.length; i++) {
            System.out.println("Ingrese el elemento "+ (i + 1) + ": ");
            vector[i]= sc.nextInt();
        }
        
        //Se muestra los elementos del vector
        
        System.out.println("Los elementos ingresados en el vector son:");
        for (int pos = 0; pos < vector.length; pos++) {
        System.out.println("Numero " + (pos + 1) + " : " + vector[pos] );
        }
       
        //Se llena la matriz
        
        System.out.println("Ingrese los elementos de la matriz");
        for (int i = 0; i < matriz.length; i++) {
            for (int e = 0; e < matriz[i].length; e++) {
            System.out.println("Ingrese el elemento [" +i+ "][" +e+ "]: " );
            matriz[i][e] = sc.nextInt();
            }
            System.out.println();    
        }
        
        //Se muestra los elementos de la matriz
        
        System.out.println("La matriz resultante es:");
        for (int filas = 0; filas < matriz.length; filas++) {
            for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
            System.out.print(matriz[filas][columnas] + " ");
            }   
            System.out.println();
            }
        
        //Busqueda de elementos en la matriz
      
        System.out.println("Busqueda de elementos del vector en la matriz");
        int numerosEncontrados = 0;
        for (int i = 0; i < vector.length; i++) {
             boolean encontrado = false;
           
             for (int filas = 0; filas < matriz.length; filas++) {
                 for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
                     if (matriz[filas][columnas] == vector[i]){
                         System.out.println("El numero " + vector[i] + " se encuentra en la posicion [" + filas + "][" + columnas + "]");
                         encontrado = true;
                         numerosEncontrados++;
                         }
                    }
                }
            }
        if (numerosEncontrados > 0) {
        System.out.println("El total de los numeros del vector que se encontraron en la matriz son: " + numerosEncontrados );
      
        }else{
        System.out.println("Ningun numero del vector fue encontrado en la matriz");
      
        }
      
        //Se genera la matriz 2 (Matriz escalada)
        
        System.out.println("Ingrese el numero con el cual se escalara la primera matriz");
        int numeroEscalar = sc.nextInt();
        
        int [] [] matriz2 = new int [tamañoM][tamañoM];
        
            for (int filas = 0; filas < matriz.length; filas++) {
                 for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
                 matriz2 [filas][columnas] = matriz[filas][columnas] * numeroEscalar;
                 }   
                }
            
        //Se muestra los elementos de la matriz 2
        
        System.out.println("La matriz 2 resultante es:");
        for (int filas = 0; filas < matriz2.length; filas++) {
            for (int columnas = 0; columnas < matriz2[filas].length; columnas++) {
            System.out.print(matriz2[filas][columnas] + " ");
            }
            System.out.println();
            }
        
        //Se genera la matriz 3 (Suma de la matriz y la matriz 2)
        
        int [] [] matriz3 = new int [tamañoM][tamañoM];
        
            for (int filas = 0; filas < matriz.length; filas++) {
                 for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
                 matriz3 [filas][columnas] = matriz[filas][columnas] + matriz2[filas][columnas];
                 }
                }
            
        //Se muestra los elementos de la matriz 3
        
        System.out.println("La matriz 3 resultante es:");
        for (int filas = 0; filas < matriz3.length; filas++) {
            for (int columnas = 0; columnas < matriz3[filas].length; columnas++) {
            System.out.print(matriz3[filas][columnas] + " ");
            }
            System.out.println();
            }
        
        //Validar si todos los numeros del vector son positivos
        boolean positivo = false;
        
        for (int i = 0; i < vector.length; i++) {
            if (vector[i] < 0){
            System.out.println("El numero " + vector[i] + " del vector no es positivo");
            positivo = true;
             }
            }
        
        if (!positivo) {
            System.out.println("Todos los numeros del vector son positivos");
        }
        
        //Validar la suma de los elementos de la matriz 1 es mayor que un numero 
        //solicitado  al usuario
        
        //Suma de los elementos de la matriz 1
        
        int matrizSumada = 0;
        
            for (int filas = 0; filas < matriz.length; filas++) {
                 for (int columnas = 0; columnas < matriz[filas].length; columnas++) {
                 matrizSumada = matriz[filas][columnas] + matrizSumada;
                 }   
                }
        //Solicitar valor para realizar la comparacion

       System.out.println("Ingrese un numero que cree que sea a mayor a la suma de los valores de la matriz 1");
       int numeroMayor = sc.nextInt(); 

       if (matrizSumada < numeroMayor){
           System.out.println("El numero "+numeroMayor+ " es mayor que la suma de elementos de la matriz 1: "+ matrizSumada);
       
       }else{
           System.out.println("El numero "+numeroMayor+ " no es mayor que la suma de elementos de la matriz 1: "+ matrizSumada);
       }      
        
   }
}
