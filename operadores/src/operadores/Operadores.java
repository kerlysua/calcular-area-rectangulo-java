/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package operadores;


public class Operadores {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int edad =20;
        boolean tieneDocumento = true;
        
        boolean puedeAcceder =(edad >= 18)&& tieneDocumento;
        
        //: Mostrar el resultado
        if (puedeAcceder){
            System.out.println("Puede acceder al servicio");
         //   verdadero
            
        }else {
            System.out.println("No puede acceder al servicio");
         // falso   
        }
        
                       
        
      }
    }
 
