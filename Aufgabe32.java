public class Aufgabe32 {

    public static void main(String[] args) {
        // loop für zehner
        for(int i = 0; i < 10; i++) {
            // loop für einser
            for(int j = 0; j < 10; j++){
                // bauen unsere schluss endliche zahl
                int num = (i * 10) + j;
                // check ob zehner oder einser 7 oder ob teilbar durch 7.
                if(i == 7 || j == 7 || num % 7 == 0) {
                    System.out.print("bumm ");
                } else {
                    System.out.print(num+" ");
                }
            }
        }
    }
}
