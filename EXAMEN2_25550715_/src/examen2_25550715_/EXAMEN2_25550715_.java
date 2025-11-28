
package examen2_25550715_;

import java.util.Scanner;

public class EXAMEN2_25550715_ {

    public static void main(String[] args) {
        Scanner captu = new Scanner(System.in);
        int valor;
        do {
            imprimirMenu();
            valor= captu.nextInt();
            switch(valor){
                case 1:
                    System.out.println("****Realizar Torre Primo****");
                    realizarTorrePrimo();
                    System.out.println("");
                    break;
                case 2:
                    System.out.println("****Realizar Torre No Primo****");
                    realizarTorreNoPrimo();
                    System.out.println("");
                    break;
            }
           }while(valor != 3);
        System.out.println("Saliste del sistema!!");
        }
        
        public static double realizarPrimos(){   
        Scanner captu = new Scanner(System.in);
        int num, contador = 2, primo = 0;
            System.out.println("Selecciona un numero");
            num = captu.nextInt();
            for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                contador++;
            }
        if (contador == 2) {
            System.out.println("Primo");
            
        }
            }
            return primo;
        }
            
        
        public static double realizarNoPrimos(){   
        Scanner captu = new Scanner(System.in);
        int num;
        double nprimo = 0;
        int contador = 2;

        System.out.print("Escribe un número: ");
        num = captu.nextInt();

        for (int i = 1; i <= num; i++) {
            if (num % i == 0) {
                contador++;
            }
        if (contador == 2) {
            System.out.println("Primo");
            nprimo = captu.nextInt();
        } else {
            System.out.println();
        }    
        }
        return nprimo;
        }
    public static void realizarTorrePrimo(){
            Scanner captu = new Scanner (System.in);
        int valor;
        double resuP;
        
        resuP= realizarPrimos();
        System.out.print("captura el valor");
        valor = captu.nextInt();
        for (int i = 1; i <= resuP; i++){
            for (int f = 1; f <= i; f++){
                System.out.print("*");
            }
           
        }
    }
        public static void realizarTorreNoPrimo(){
            Scanner captu = new Scanner (System.in);
        int valo;
        double resuP;
        resuP= realizarNoPrimos();
        System.out.print("captura el valor");
        valo = captu.nextInt();
        for (int i = 1; i <= resuP; i++){
            for (int f = 1; f <= i; f++){
                System.out.print("*");
            }
            System.out.println(); 
        }
        }

               
    public static void imprimirMenu(){
        System.out.println("**!!Bienvenido a la Piramide Prima!!**");
        System.out.println("**!!Elige la opcion de primos!!**");
        System.out.println("1. Mostrar torres de primos");
        System.out.println("2.  Mostrar torres de no primos");
        
    }
}

