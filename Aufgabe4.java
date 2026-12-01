
public class Aufgabe4 {

    public static void main(String[] args) {
        int x1 = 20; // untereschranke *10
        int x2 = 40; // ober scharanke *10
        int step = 1; // step breite *10

        System.out.println("");

        // funktioniert nur mit 1. nachkomma stelle.
        // für 2 nachkommestellen *100...
        for(int x = x1; x <= x2; x = x + step){
            double xDouble = (double)x/10;
            double y = 20*xDouble*xDouble-100*xDouble+129.5;
            int yQuant = (int) y;

            System.out.printf("x: %.2f | ", xDouble);
            System.out.printf("y: %.2f | ", y);
            System.out.printf("yq: %d | \n", yQuant);

            if( x == 25){
                System.out.println("Minimum!");
            }
        }
    }
}
