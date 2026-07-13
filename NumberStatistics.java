import java.util.Scanner;
public class NumberStatistics {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);
        int unos;
        int brojUnesenihBrojeva = 0;
        int suma = 0;
        int najveciBroj = 0;
        int najmanjiBroj = 0;
        boolean prviBroj = true;

        System.out.println("Unesite prirodne brojeve - unos ce se prekinuti cim se unese 0!");

        do {
            unos = scanner.nextInt();
            if(unos != 0) {
                brojUnesenihBrojeva++;
                suma += unos;

                if(prviBroj){
                    najveciBroj = unos;
                    najmanjiBroj = unos;

                    prviBroj = false;
                }
                if (unos > najveciBroj) {
                    najveciBroj = unos;
                }
                if (unos < najmanjiBroj) {
                    najmanjiBroj = unos;
                }
            }
        }while(unos != 0);

    if(brojUnesenihBrojeva != 0){
        double prosjek = (double) suma / brojUnesenihBrojeva;
        System.out.println("Broj unesenih vrijednosti: " + brojUnesenihBrojeva);
        System.out.println("Zbroj: " + suma);
        System.out.println("Prosjek: " + prosjek);
        System.out.println("Najveci broj: " + najveciBroj);
        System.out.println("Najmanji broj: " + najmanjiBroj);
    }else {
        System.out.println("Nije unesena niti jedna vrijednost!");
    }

    }
}
