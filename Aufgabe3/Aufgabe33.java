package Aufgabe3;
import java.util.Scanner;

public class Aufgabe33 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int x1 = 0;
        int x2 = 0;
        int t = 0;

        boolean isValidx1 = false;
        do{
            System.out.println("erste zahl eingeben (>0):");
            if(scanner.hasNextInt()){
                int tmp = scanner.nextInt();
                if(tmp > 0){
                    x1 = tmp;
                    isValidx1 = true;
                }
            } else {
                scanner.next();
            }
        }while(!isValidx1);

        boolean isValidx2 = false;
        do{
            System.out.println("letzte zahl eingeben (> erste zahl):");
            if(scanner.hasNextInt()){
                int tmp = scanner.nextInt();
                if(tmp > x1) {
                    x2 = tmp;
                    isValidx2 = true;
                }
            } else {
                scanner.next();
            }
        }while(!isValidx2);

        boolean isValidt = false;
        do{
            System.out.println("teiler eingeben (3 - 8):");
            if(scanner.hasNextInt()){
                int tmp = scanner.nextInt();
                if(tmp < 9 && tmp > 2){
                    t = tmp;
                    isValidt = true;
                }
            } else {
                scanner.next();
            }
        }while(!isValidt);

        for(int i = x1; i <= x2; i++){
            if(i % t == 0){
                System.out.println("bumm");
            } else {
                int n = i;
                boolean foundt = false;
                while (n > 0 && !foundt) {
                    if(n % 10 == t) {
                        System.out.println("bumm");
                        foundt = true;
                    } else {
                        n = n / 10;
                    }
                }
                if(!foundt) {
                    System.out.println(i);
                }
            }
        }
        scanner.close();
    }
}
