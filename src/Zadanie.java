import java.util.Random;
import java.util.Scanner;

public class Zadanie {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            int liczbaKostek = 0;
            while (true) {
                System.out.println("Podaj liczbę z zakresu od 3 do 10:");
                liczbaKostek = scanner.nextInt();
                if (liczbaKostek >= 3 && liczbaKostek <= 10) break;
            }

            int[] rzuty = new int[liczbaKostek];
            for (int i = 0; i < liczbaKostek; i++) {
                rzuty[i] = random.nextInt(6) + 1;
                System.out.println("Kostka " + (i + 1) + ": " + rzuty[i]);
            }

            int suma = 0;
            for (int i = 1; i <= 6; i++) {
                int licznik = 0;
                for (int r : rzuty) {
                    if (r == i) licznik++;
                }
                if (licznik > 1) suma += i * licznik;
            }

            System.out.println("Liczba uzyskanych punktów: " + suma);
            System.out.println("Jeszcze raz? (t/n)");
            String odpowiedz = scanner.next();
            if (odpowiedz.equalsIgnoreCase("n")) break;
        }
    }
}
