package org.example;

import java.util.Scanner;
import java.util.random.*;

public class Main {
    static void main() {
        /*
        Por corregir: hay que trasladar tod0 una funcion separada y ver que se puede cambiar para hacerlo mas rapido tal vez
         */

        System.out.println("""
                \uD83C\uDFAE ¡Bienvenido al Desafío Numérico!
                
                El objetivo es simple: he pensado un número secreto y tú debes adivinarlo antes de que se agoten tus intentos.
                
                Aquí tienes las reglas:
                
                    Pistas en cada intento: Si tu número es muy alto, te diré que es mayor al secreto. Si es muy bajo, te diré que es menor.
                
                    Límite de intentos: Tienes un total de 5 intentos para lograrlo.
                
                    Final del juego: El juego termina cuando logres adivinar el número exacto o cuando se te acaben las oportunidades.
                
                ¡Prepárate! ¿Podrás descubrir el número antes de que el contador llegue a cero?""");

        var scanner = new Scanner(System.in);
        final int numeroFinal = randomNumber();
        int numeroDeVidas = 5;
        int numero;

        do {
            System.out.println("Indica el numero a eleccion: ");
            numero = scanner.nextInt();
            if(numero < numeroFinal){
                System.out.println("El numero "+ numero +" es menor al numero por adivinar");
                numeroDeVidas--;
                System.out.println("Numero de vidas: "+numeroDeVidas);
            }else if(numero > numeroFinal){
                System.out.println("El numero "+ numero +" es mayor al numero por adivinar");
                numeroDeVidas--;
                System.out.println("Numero de vidas: "+numeroDeVidas);
            }else {
                System.out.println("Felicitaciones, adivinaste el numero!!");
                numeroDeVidas= -1;
            }

        }while( numeroDeVidas > 0);

        if(numeroDeVidas == 0){
            System.out.println("Excediste el numero de intentos, perdiste el juego!!");
            System.out.println("El numero correcto era: "+numeroFinal);
        }

    }

    public static int randomNumber(){
        return RandomGenerator.getDefault().nextInt(1, 100);
    }

}
