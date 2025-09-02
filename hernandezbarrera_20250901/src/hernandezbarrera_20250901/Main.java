/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hernandezbarrera_20250901;

/**
 *
 * @author UFG
 */

import java.util.Scanner;
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        matriz();
    }
    
    
    public static void matriz() {
        // se INSTANCIA EL SCANNER PÁRA LEER MATRIZ
        Scanner scanner = new Scanner(System.in);
        //INSTANCIA MATRIZ TIPO INT
        int[][] matriz = new int[3][3];
        int suma = 0; //VARIABLE PARA SUMA DE VALORES
        int total_elementos = 0;//CONTADOR DE ELEMENTOS
        double promedio = 0d;//CÁLCULO DEL PROMEDIO
        
        //SALIDA AL USUARIO PARA INDICAR QUE DEBE INGRESAR DATOS
        System.out.println("Ingrese los valores para una matriz 3x3");
        
        //SE RECORRE PRIMERO LAS FILAS CON UNA ESTRUCTURA DE CONTROL
        //TIPO FOR
        //PARA OBTENER EL VALOR DE CADA CELDA
        for (int i=0; i<matriz.length; i++) {
            
            total_elementos += matriz[i].length;
            //se recorre las columnas de la matriz
            for(int j=0; j < matriz[i].length; j++) {
                //imprime peticion al usuario para ingresar datos
                System.out.println("Elemento [ " +i+ "] [ "+j+"]");
                matriz[i][j] = scanner.nextInt();
            } 
        }
            
            System.out.println("Matriz ingresada: ");
            
            for(int x = 0; x < matriz.length; x++) {
                
                for(int y = 0; y < matriz[x].length; y++) {
                    
                    System.out.print(matriz[x][y]+" ");
                    
                    suma+= matriz[x][y];
                }
                //se imprime un salto de línea
                System.out.println();
                
            }
            
            promedio = (double) suma/total_elementos;
            
            
            
            System.out.println("La sumatoria total de los elementos es: "+suma+ ", la cantidad de elementos digitados es "+ total_elementos);

            System.out.println("El promedio de edad es: "+ promedio);
            
            scanner.close();
           
        
        
    }
    
}
