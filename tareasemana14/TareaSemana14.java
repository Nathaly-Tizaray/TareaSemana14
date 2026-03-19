/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareasemana14;
import java.util.Scanner;

/**
 *
 * @author LENOVO
 */
public class TareaSemana14 {

    /**
     * @param n1
     * @param n2
     * @param n3
     * @return 
     */
   
        // Promedio Estudiante
       public static double promedio( double n1, double n2, double n3){
            return ( n1 + n2 + n3)/3;
       }
       public static void main (String[]args){
            
           try (Scanner SC = new Scanner ( System.in)) {
               String nombre;
               double n1, n2, n3, p ;
               // Entrada de Datos
              
               System.out.println("ingrese nombre");
               nombre= SC.nextLine();
               
               System.out.println("ingrese nota una:");
               n1=SC.nextDouble();
               
               System.out.println("ingrese nota dos");
               n2=SC.nextDouble();
               
               System.out.println("ingrese  nota tres");
               n3=SC.nextDouble();
               
               // Resultado
               p= promedio (n1, n2 ,n3);
               if(p>=7){
                   System.out.println( nombre +   " aprobado");
               }else {
                   System.out.println( nombre +  " reprobadO" );
               }
           }
        }
    }
    

