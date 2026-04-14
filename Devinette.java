package tp3;

import java.util.Random;
import java.util.Scanner;

public class Devinette {

        public static void main(String[] args) {

            Scanner sc     = new Scanner(System.in);
            Random random = new Random();


            int nombreSecret = random.nextInt(10) + 1;
            int tentatives   = 0;
            boolean gagne    = false;

            System.out.println("===  Jeu de devinette ===");
            System.out.println("Devinez le nombre secret entre 1 et 10 !");

            while (!gagne) {
                System.out.print("Votre proposition : ");
                int saisie = sc.nextInt();
                tentatives++;

                if (saisie < nombreSecret) {
                    System.out.println(" Plus grand !");
                } else if (saisie > nombreSecret) {
                    System.out.println(" Plus petit !");
                } else {
                    gagne = true;
                    System.out.println(" Bravo ! Vous avez trouvé le nombre " + nombreSecret + " !");
                }
            }

            int score;
            if      (tentatives == 1) score = 100;
            else if (tentatives == 2) score = 80;
            else if (tentatives == 3) score = 60;
            else if (tentatives <= 5) score = 40;
            else                      score = 20;

            System.out.println(" Nombre de tentatives : " + tentatives);
            System.out.println(" Votre score          : " + score + " / 100");

            sc.close();
        }
    }


