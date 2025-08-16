/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package empleados3;

import java.util.Scanner;

/**
 *
 * @author mayqm
 */
public class Empleados3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Ingrese la cantidad de empleados: ");
        int n = sc.nextInt();
        
        int entre100y300 = 0;
        
        int masDe300 = 0;
        double total = 0;
        
        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese sueldo del empleaado " + i + ": ");
            double sueldo = sc.nextDouble();
            
            if (sueldo >= 100 && sueldo <= 300) {
                entre100y300++;
            } else if (sueldo > 300) {
                masDe300++;
            }
            
            total += sueldo;
        }
        
        System.out.println("Empleados con sueldo entre Q100 y Q300: " + entre100y300);
        System.out.println("Empleados con sueldo mayor a Q300: " + masDe300);
        System.out.println("Total que paga la empresa: Q" + total);
    }
}

    
    

