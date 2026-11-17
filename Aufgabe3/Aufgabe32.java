package Aufgabe3;
public class Aufgabe32 {

    public static void main(String[] args) {
        for(int i = 0; i < 10; i++) {
            for(int j = 0; j < 10; j++){
                int num = (i * 10) + j;
                if(i == 7 || j == 7 || num % 7 == 0) {
                    System.out.print("bumm ");
                } else {
                    System.out.print(num+" ");
                }
            }
        }
    }
}
