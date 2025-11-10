package vecka5;


//Skriv ett "Gissa talet"-spel där datorn väljer ett slumpmässigt tal mellan 1 och 100, och användaren får gissa vilket tal det är. Programmet ska ge feedback om gissningen är för hög eller för låg. Användaren gissar tills den har gissat rätt tal.

import java.util.Scanner;

public class Spel {
    static void main(String[] args) {
        Scanner s = new Scanner(System.in);


        int mittHelTal = s.nextInt();
        int slumpTal = (int) (Math.random() * 100) + 1;

        do {
            if (slumpTal > mittHelTal) {
                System.out.println("Ditt tal är för lågt, gissa igen :");
                mittHelTal = s.nextInt();
            } else {
                System.out.println("Ditt tal är för högt!");
                mittHelTal = s.nextInt();
            }

        }while (slumpTal != mittHelTal);
        System.out.println("Grattis du gissade rätt !");
    }


}

