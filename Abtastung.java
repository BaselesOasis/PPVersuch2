
public class Abtastung {

    public static void main(String[] args) {

        for (int x = 20; x <= 40; x += 1) {
            double w = x / 10.0;
            double y = 20 * w * w - 100 * w + 129.5;
            int z = (int)y;
            System.out.printf("x = %.1f | f(x) = %.4f | z = %d", w, y, z);
            if (x == 25) {
                System.out.println(" | Minimum!");
            } else {
                System.out.println();
            }
        }
    }
}
