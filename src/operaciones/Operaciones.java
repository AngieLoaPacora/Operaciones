package operaciones;

import java.util.Scanner;

public class Operaciones {
    
    public static void main(String[] args) {
        
        Scanner teclado=new Scanner(System.in);
        double num1,num2,suma;
        
        System.out.println("Ingrese el primer numero a operarara");
       num1= teclado.nextDouble();
        
        System.out.println("Ingrese el segundo numero a operarara");
        num2=teclado.nextDouble();
        
        suma= num1 / num2;
        
        
        System.out.println("El resultaado es:" +suma);
        
        
    }
}
