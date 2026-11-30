
public class Aufgabe4 {

    public static void main(String[] args) {
        double x1 = 2.0;
        double x2 = 4.0;
        double step = 0.1;

        // loops über double sind eigentlich anti pattern. man könnte mit 10 multiplizieren und dann mit int durchgehen.
        for(double x = x1; x <= x2 + 1e-9; x = x + step) { // nur x <= x2 würde nicht funktionieren da 3.9d + 0.1d ~ 4.0 ist aber nicht genau.daher ein wenig toleranz.
            // setzen y für diesen loop
            double y = 20*x*x-100*x+129.5;
            int yQuant = (int) y;

            System.out.printf("x: %.2f ; ", x);
            System.out.printf("y: %.2f ; ", y);
            System.out.printf("yq: %d ; \n", yQuant);

            if(Math.abs(x - 2.5) < 1e-9){ // wir treffen nie genau 2.5 auch wenn es in der konsole stehet daher minimal tolleranz.
                System.out.println("Minimum!");
            }
        }

        System.out.println("");

        // okay ich habe das ganze nochmal so gemacht das wir keine nachkomme stellen in der schleife haben.
        // die grenz werte siend einafch 10x die werte von oben
        for(int x = 20; x <= 40; x = x + (int)(step * 10)){
            double xDouble = (double)x/10;
            double y = 20*xDouble*xDouble-100*xDouble+129.5;
            int yQuant = (int) y;

            System.out.printf("x: %.2f ; ", xDouble);
            System.out.printf("y: %.2f ; ", y);
            System.out.printf("yq: %d ; \n", yQuant);

            if( x == 25){ // wir treffen nie genau 2.5 auch wenn es in der konsole stehet daher minimal tolleranz.
                System.out.println("Minimum!");
            }
        }
    }
}
