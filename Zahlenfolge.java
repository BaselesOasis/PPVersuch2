public class Zahlenfolge{

    public static void main(String[] args){

        int x;
        int a, b, c;

        for (x=0; x<=99; x++){

            if (x%7==0 || x%10==7 || x/10==7){
                System.out.println("bumm");
            }
            else {
                System.out.println(x);
            }
        }

        for (a=0; a<=9; a++){ // zehner
            for (b=0; b<=9; b++){ // einser
                c = 10*a+b;

                if (c%7==0 || a == 7 || b ==7){
                    System.out.println("bumm");
                }
                else {
                    System.out.println(c);
                }
            }
        }
    }
}
