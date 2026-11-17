package Aufgabe2;
import java.util.Scanner;

public class Aufgabe2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = 0;
        do {
            System.out.println("offset angeben (1 - 25)");
            if(scanner.hasNextInt()){
                n = scanner.nextInt();
            } else {
                scanner.next();
            }
        } while(n < 1 || n > 25);
        scanner.nextLine();
        // das ist hier weil anscheinend nextint() das \n stehen läst was dann
        // von nextLine() unten eingelesen wurde und dadurch keinen input erlaubte.

        System.out.println("gebe deinen String ein:");
        StringBuffer input = new StringBuffer();
        input.append(scanner.nextLine());

        boolean decodMode = false;
        boolean isValid = false;
        do{
            System.out.println("encode oder decode (e, d)");
            switch (scanner.next().toLowerCase().charAt(0)) {
            	case 'e':
            		decodMode = false;
                    isValid = true;
            		break;
                case 'd':
                    decodMode = true;
                    isValid = true;
                    break;

            	default:
            		break;
            }
        } while(!isValid);

        StringBuffer output = new StringBuffer();

        for(int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            // umlaute werden ignoriert
            if(currentChar >= 'A' && currentChar <= 'Z'){
                if(decodMode){
                    output.append((char)(((currentChar - 'A') + (26 - n))% 26 + 'A'));
                } else {
                    output.append((char)(((currentChar - 'A') + n)% 26 + 'A'));
                }
            } else if(currentChar >= 'a' && currentChar <= 'z'){
                if(decodMode){
                    output.append((char)(((currentChar - 'a') + (26 - n))% 26 + 'a'));
                } else {
                    output.append((char)(((currentChar - 'a') + n)% 26 + 'a'));
                }
            } else {
                output.append(currentChar);
            }
        }

        System.out.println("input: "+input);
        System.out.println("output: "+output);

        scanner.close();
    }
}
