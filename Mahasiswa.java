import java.util.ArrayList;
import java.util.Scanner;

public class Mahasiswa {
    private String name;
    private String nim;
    private String password;
    private ArrayList<Assignment> assignments = new ArrayList<>();

    public Mahasiswa(String name, String nim, String password) {
        this.name = name;
        this.nim = nim;
        this.password = password;
    }

    // REGISTER
    public static Mahasiswa register(Scanner scanner, ArrayList<Mahasiswa> mahasiswa) {
        System.out.print("Insert name     : ");
        String name = scanner.nextLine();

        System.out.print("Insert NIM      : ");
        String nim = scanner.nextLine();

        for (Mahasiswa m : mahasiswa) {
            if (m.nim.equalsIgnoreCase(nim)) {
                System.out.println("NIM already registered!");
                return null;
            }
        }

        System.out.print("Insert password : ");
        String password = scanner.nextLine();

        Mahasiswa m = new Mahasiswa(name, nim, password);
        mahasiswa.add(m);
        System.out.println("Register success!");
        return m;
    }

    // LOGIN
    public static Mahasiswa login(Scanner scanner, ArrayList<Mahasiswa> mahasiswa) {
        System.out.print("NIM       : ");
        String nim = scanner.nextLine();

        System.out.print("Password  : ");
        String password = scanner.nextLine();

        for (Mahasiswa m : mahasiswa) {
            if (m.nim.equalsIgnoreCase(nim) && m.password.equals(password)) {
                System.out.println("Login success!");
                return m;
            }
        }
        System.out.println("Incorrect NIM or password!");
        return null;
    }

    // MAHASISWA MENU
    public void loggedInMenu(Scanner scanner) {
        int option;
        do {
            System.out.println("\n===== STUDENT MENU =====");
            System.out.println("Welcome, " + name);
            System.out.println("1. Assignment");
            System.out.println("0. Logout");
            System.out.print("Choose: ");

            option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                Assignment.assignmentMenu(scanner, this);
            }

            else if (option == 0) {
                System.out.println("Logout success!");
                break;
            }
        } while (option != 0);
    }

    public ArrayList<Assignment> getAssignments() {
        return assignments;
    }
}