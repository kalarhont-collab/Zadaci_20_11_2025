import java.util.InputMismatchException;
import java.util.Scanner;

public class PizzaParty {

    public static int izracunajSnite(int brojPizza, int brojLjudi)  {

        int brojSnita = brojPizza * 8;

        return brojSnita / brojLjudi;

    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Koliko pizza je naručeno?");
            int brojPizza = sc.nextInt();

            System.out.println("Koliko je ljudi na zabavi?");
            int brojLjudi = sc.nextInt();

            int snitePoOsobi = izracunajSnite(brojPizza, brojLjudi);

            System.out.println("Svaka osoba dobiva " + snitePoOsobi + " šnita/e");

        } catch (ArithmeticException e) {
            System.out.println("Greška: Ne možemo podijeliti pizzu na 0 ljudi.");
        } catch (InputMismatchException e) {
            System.out.println("Greška: Molimo unesite samo cijele brojeve.");


        }

    }

}
