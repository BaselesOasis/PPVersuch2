import java.util.Scanner;

public class Aufgabe2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // loop till we have an valid input 1 - 25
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

        // let user input string no loop cause for all we care could be "" or "123nvnfe" does not mater
        System.out.println("gebe deinen String ein:");
        // string buffer means we can change it unlike strings
        StringBuffer input = new StringBuffer();
        input.append(scanner.nextLine());

        boolean decodeMode = false;
        // loop bis wir eine valide mode auswah bekommen haben.
        boolean isValid = false;
        do{
            System.out.println("encode oder decode (e, d)");
            // etwas unschön
            switch (scanner.next().toLowerCase().charAt(0)) {
            	case 'e':
            		decodeMode = false;
                    isValid = true;
            		break;
                case 'd':
                    decodeMode = true;
                    isValid = true;
                    break;

            	default:
            		break;
            }
        } while(!isValid);

        StringBuffer output = new StringBuffer();


        // wir berechnen hier unseren ofset.
        // int shift = decodemode ? (26 - n) : n
        int shift;
        if(decodeMode){
            shift = 26 - n;
        } else {
            shift = n;
        }

        // loop over jeden buchstaben in unserem input
        for(int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            // umlaute werden ignoriert
            // wir "verschlüsseln" nur ascii buchstaben
            if(currentChar >= 'A' && currentChar <= 'Z'){
                output.append((char)(((currentChar - 'A') + shift)% 26 + 'A'));
            } else if(currentChar >= 'a' && currentChar <= 'z'){
                output.append((char)(((currentChar - 'a') + shift)% 26 + 'a'));
            } else {
                output.append(currentChar);
            }
        }

        System.out.println("input: "+input);
        System.out.println("output: "+output);

        scanner.close();
    }
}
