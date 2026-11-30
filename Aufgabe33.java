
import java.util.Scanner;

public class Aufgabe33 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x1 = 0;
        int x2 = 0;
        int teiler = 0;

        boolean isValidx1 = false;
        do{ // loop bis wir eine valide zahl gefunden haben
            System.out.println("erste zahl eingeben (>0):");
            if(scanner.hasNextInt()){ // check ob wir einen validen int im input finden
                int tmp = scanner.nextInt(); // wenn ja dan lesen wir ihn ein
                if(tmp > 0){
                    x1 = tmp;
                    isValidx1 = true;
                }
            } else {
                scanner.next(); // "next" um weiter eingabe zu bekommen ansonsten inf loop
            }
        }while(!isValidx1);

        boolean isValidx2 = false;
        do{ // loop bis wir eine valide zahl haben
            System.out.println("letzte zahl eingeben (> erste zahl):");
            if(scanner.hasNextInt()){
                int tmp = scanner.nextInt();
                if(tmp > x1) {
                    x2 = tmp;
                    isValidx2 = true;
                }
            } else {
                scanner.next(); // "next" um weiter eingabe zu bekommen ansonsten inf loop
            }
        }while(!isValidx2);

        boolean isValidt = false;
        do{
            System.out.println("teiler eingeben (3 - 8):");
            if(scanner.hasNextInt()){
                int tmp = scanner.nextInt();
                if(tmp < 9 && tmp > 2){
                    teiler = tmp;
                    isValidt = true;
                }
            } else {
                scanner.next();
            }
        }while(!isValidt);

        for(int i = x1; i <= x2; i++){
            if(i % teiler == 0){ // basic check auf teilbarkeit
                System.out.println("bumm");
            } else {
                int n = i;
                boolean foundTeiler = false;
                while (n > 0 && !foundTeiler) { // wäherend wir unseren teiler nicht gefunden haben und >0
                    if(n % 10 == teiler) { // mod 10 um alles bis letzte ziffer los zu werden um zu schauen ob es teiler ist
                        System.out.println("bumm");
                        foundTeiler = true;
                    } else { // wenn nicht dann werden wir die letzte stelle los und wiederholen (mit int wird auto gegen null gerundet)
                        n = n / 10;
                    }
                }
                if(!foundTeiler) {
                    System.out.println(i);
                }
            }
        }
        scanner.close();
    }
}
