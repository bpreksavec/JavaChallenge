import java.util.Scanner;

public class NumberStatistics2 {

    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        double[] brojevi = new double[10];
        double suma = 0;
        boolean prviBroj = true;
        double najveciBroj = 0;
        double najmanjiBroj = 0;

        System.out.println("Unesite niz od 10 brojeva:");

        for(int i = 0; i < brojevi.length; i++) {
            brojevi[i] = scanner.nextDouble();
        }

        for(int i = 0; i < brojevi.length; i++){
            suma += brojevi[i];
            if(prviBroj){
                najveciBroj = brojevi[i];
                najmanjiBroj = brojevi[i];

                prviBroj = false;
            } else {
                if(najveciBroj < brojevi[i]){
                    najveciBroj = brojevi[i];
                }
                if(najmanjiBroj > brojevi[i]){
                    najmanjiBroj = brojevi[i];
                }
            }
        }

        double prosjek = suma / brojevi.length;

        System.out.println("-----------------------");
        System.out.println("Najveći broj je: " + najveciBroj);
        System.out.println("Najmanji broj je: " + najmanjiBroj);
        System.out.println("Prosjek je: " + prosjek);
        System.out.println("Zbroj je: " + suma);
        System.out.println("-----------------------");

        scanner.close();
    }
}
