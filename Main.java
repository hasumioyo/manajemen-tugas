import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Mahasiswa> mahasiswa = new ArrayList<>();

        int auth;
        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            auth = scanner.nextInt();
            scanner.nextLine();

            if (auth == 1) {
                Mahasiswa m = Mahasiswa.register(scanner, mahasiswa);
                if (m != null) {
                    m.loggedInMenu(scanner);
                }
            } 

            else if (auth == 2) {
                Mahasiswa m = Mahasiswa.login(scanner, mahasiswa);
                if (m != null) {
                    m.loggedInMenu(scanner);
                }
            }
        } while (auth != 0);
        System.out.println("Program terminated.");
    }
}