import java.util.Scanner;
public class LinearSearchArray {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int indeks = -1;

        System.out.print("Koliko brojeva želite unijeti?: ");
        int velicinaNiza = scanner.nextInt();

        double[] brojevi = new double[velicinaNiza];
        double[] obrnutiNiz = new double[velicinaNiza];

        System.out.println("Unesite niz velicine "+ velicinaNiza);
        for (int i = 0; i < brojevi.length; i++){
            brojevi[i] = scanner.nextDouble();
        }

        System.out.print("Unesite broj koji želite pronaći: ");
        double trazeniBroj = scanner.nextDouble();

        for(int i = 0; i < brojevi.length; i++){
            if(brojevi[i] == trazeniBroj){
                indeks = i;
                break;
            }
        }

        if(indeks != -1){
            System.out.println("Broj je pronađen na indeksu: " + indeks);
        }
        else {
            System.out.println("Broj nije pronađen");
        }

        for(int i = 0; i < brojevi.length; i++){
            obrnutiNiz[i] = brojevi[brojevi.length-i-1];
        }

        for (int i = 0; i < obrnutiNiz.length; i++){
            System.out.println(obrnutiNiz[i]);
        }

        scanner.close();
    }
}
