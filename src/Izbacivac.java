import java.util.Scanner;

public class Izbacivac {


    public static void provjeriDob(int dob) {

        if (dob < 18) {
            throw new IllegalArgumentException("Premlad za ulazak.");
        } else if (dob > 100) {
            throw new IllegalArgumentException("Osobna iskaznica izgleda lažno.");
        } else {
            System.out.println("Dobrodošli u klub!");
        }

    }

    public static void main(String[] args) {

        System.out.println("Dobrodošli u Club Java.");

        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Koliko imate godina?");
            int dob = sc.nextInt();

            provjeriDob(dob);

        } catch (IllegalArgumentException e) {
            System.out.println("Ulaz zabranjen: " + e.getMessage());

        }

    }

}