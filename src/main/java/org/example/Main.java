import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String heslo = "Spravneheslo";
        String ZadaneHeslo = "";

        while (true) {
            System.out.println("Zadejte heslo");

            ZadaneHeslo = sc.next();

            if (ZadaneHeslo.equals(heslo)) {
                System.out.println("Přístup povolen");
                break;
            }

            System.out.println("Nesprávné heslo!!!!!");
        }
    }
}