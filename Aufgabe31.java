public class Aufgabe31 {

    public static void main(String[] args) {
        for(int i = 0; i < 100; i++) {
            // check ob i teilbar durch 7 oder (7 in zehner oder einser)
            if( i % 7 == 0 || ((i / 10) == 7 ) || (i % 10) == 7){
                System.out.print("bumm ");
            } else {
                System.out.print(i+" ");
            }
        }
    }
}
