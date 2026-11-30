
public class Aufgabe4 {

    public static void main(String[] args) {
        double x1 = 2.0;
        double x2 = 4.0;
        double step = 0.1;

        System.out.println("");

        // funktioniert nur mit 1. nachkomma stelle.
        // die grenz werte siend einafch 10x die werte von oben
        for(int x = (int)(x1 * 10); x <= (int)(x2 * 10); x = x + (int)(step * 10)){
            double xDouble = (double)x/10;
            double y = 20*xDouble*xDouble-100*xDouble+129.5;
            int yQuant = (int) y;

            System.out.printf("x: %.2f | ", xDouble);
            System.out.printf("y: %.2f | ", y);
            System.out.printf("yq: %d | \n", yQuant);

            if( x == 25){ // wir treffen nie genau 2.5 auch wenn es in der konsole stehet daher minimal tolleranz.
                System.out.println("Minimum!");
            }
        }
    }
}
