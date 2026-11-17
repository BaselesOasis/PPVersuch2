import java.util.Scanner;

public class Aufgabe1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean stopSignal = false;
        while(!stopSignal) {
            int portNumber = -1;

            do {
                System.out.println("gebe Portnummer ein:");
                if(scanner.hasNextInt()){
                    portNumber = scanner.nextInt();
                } else {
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
            } else {
                System.out.println("typ: dynamic");
            }

            System.out.println("möchten sie eine weiter Portnummer einsehen? (j/n)");
            if(scanner.next().toUpperCase().charAt(0) == 'N') { // erlaubt auch nein als antwort oder no.
                stopSignal = true;
            }
        }
        scanner.close();
    }
}
