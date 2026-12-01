import java.util.Scanner;

public class Aufgabe1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean stopSignal = false;
        while(!stopSignal) {
            // -1 because its not a valid portnumber
            int portNumber = -1;

            // loop til valid port number
            do {
                System.out.println("Bitte Portnummer eingeben:");
                if(scanner.hasNextInt()){
                    // check if the input is a valid int
                    portNumber = scanner.nextInt();
                } else {
                    // nächster input (ohen scanner.next() ist in einem endlos loop.)
                    scanner.next();
                }
            } while(portNumber < 0 || portNumber > 65535);

            if(portNumber <= 1023) {
                System.out.println("typ: well-known");
                switch (portNumber) {
                	case 21:
                        System.out.println("Dienst: FTP");
                		break;
                    case 23:
                        System.out.println("Dienst: Telnet");
                        break;
                    case 25:
                        System.out.println("Dienst: SMTP");
                        break;
                    case 80:
                        System.out.println("Dienst: HTTP");
                        break;
                    case 143:
                        System.out.println("Dienst: IMAP");
                        break;
                	default:
                        System.out.println("Dienst: Sonstiger Dienst");
                		break;
                }
            } else if(portNumber < 49152) {
                System.out.println("typ: registered");
            // ansonsten dynamic
            } else {
                System.out.println("typ: dynamic");
            }

            // check ob user weiter machen möchte
            System.out.println("möchten sie eine weitere Portnummer einsehen? (j/n)");
            // nicht case sensitive, alles auqen N oder n wird als ja gewertet.
            if(scanner.next().toUpperCase().charAt(0) == 'N') { // erlaubt auch nein als antwort oder no.
                stopSignal = true;
            }
        }
        scanner.close();
    }
}
