import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
// import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Assignment {
    private String title;
    private String description;
    private LocalDateTime dueDate;
    private Priority priority;
    private Status status;

    // private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Assignment(String title, String description, LocalDateTime dueDate, Priority priority) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.priority = priority;
        this.status = Status.PENDING;
    }

    // ASSIGNMENT MENU
    public static void assignmentMenu(Scanner scanner, Mahasiswa mahasiswa) {
        ArrayList<Assignment> assignments = mahasiswa.getAssignments();
        int option;

        do {
            System.out.println("\n===== ASSIGNMENT MENU =====");
            // REMINDER
            Reminder.showNearestReminder(mahasiswa);

            System.out.println("1. Assignment List");
            System.out.println("2. Add Assignment");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> showAssignmentList(scanner, assignments);
                case 2 -> addAssignment(scanner, assignments);
            }
        } while (option != 0);
    }

    // LIST
    private static void showAssignmentList(Scanner scanner, ArrayList<Assignment> assignments) {
        if (assignments.isEmpty()) {
            System.out.println("No assignment yet.");
            return;
        }

        System.out.println("\n=== ASSIGNMENT LIST ===");
        for (int i = 0; i < assignments.size(); i++) {
            System.out.print("[" + (i + 1) + "] ");
            assignments.get(i).simpleDisplay();
        }

        System.out.print("Choose assignment: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 0 || choice > assignments.size()) return;

        Assignment selected = assignments.get(choice - 1);

        if (selected.status == Status.DONE) {
            System.out.println("This assignment is DONE.");
            return;
        }

        assignmentDetailMenu(scanner, selected);
    }

    // DETAIL
    private static void assignmentDetailMenu(Scanner scanner, Assignment a) {
        int option;
        do {
            System.out.println("\n===== ASSIGNMENT DETAIL =====");
            a.fullDisplay();
            System.out.println("1. Edit Title");
            System.out.println("2. Edit Description");
            System.out.println("3. Edit Due Date");
            System.out.println("4. Edit Priority");
            System.out.println("5. Edit Status");
            System.out.println("0. Back");
            System.out.print("Choose: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.print("New title: ");
                    a.title = scanner.nextLine();
                }
                case 2 -> {
                    System.out.print("New description: ");
                    a.description = scanner.nextLine();
                }
                case 3 -> {
                    // System.out.print("New date (yyyy-MM-dd): ");
                    // a.dueDate = LocalDateTime.parse(scanner.nextLine());
                    System.out.print("New date (yyyy-MM-dd): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());

                    System.out.print("New time (HH:mm): ");
                    LocalTime time = LocalTime.parse(scanner.nextLine());

                    a.dueDate = LocalDateTime.of(date, time);
                }
                case 4 -> {
                    int p;
                    do {
                        System.out.println("Choose Priority:");
                        System.out.println("1. LOW");
                        System.out.println("2. MEDIUM");
                        System.out.println("3. HIGH");
                        System.out.print("Choose: ");

                        p = scanner.nextInt();
                        scanner.nextLine();

                        switch (p) {
                            case 1 -> a.priority = Priority.LOW;
                            case 2 -> a.priority = Priority.MEDIUM;
                            case 3 -> a.priority = Priority.HIGH;
                            default -> System.out.println("Invalid choice!");
                        }
                    } while (p < 1 || p > 3);
                }
                case 5 -> {
                    int s;
                    do {
                        System.out.println("Choose Status:");
                        System.out.println("1. PENDING");
                        System.out.println("2. ON_PROGRESS");
                        System.out.println("3. DONE");
                        System.out.print("Choose: ");

                        s = scanner.nextInt();
                        scanner.nextLine();

                        switch (s) {
                            case 1 -> a.status = Status.PENDING;
                            case 2 -> a.status = Status.ON_PROGRESS;
                            case 3 -> a.status = Status.DONE;
                            default -> System.out.println("Invalid choice!");
                        }
                    } while (s < 1 || s > 3);
                }
            }
        } while (option != 0);
    }

    // ADD
    private static void addAssignment(Scanner scanner, ArrayList<Assignment> assignments) {
        System.out.print("Title       : ");
        String title = scanner.nextLine();

        System.out.print("Description : ");
        String description = scanner.nextLine();

        // System.out.print("Due Date (yyyy-MM-dd HH:mm): ");
        // LocalDateTime dueDate = LocalDateTime.parse(scanner.nextLine(), formatter);

        System.out.print("Due Date (yyyy-MM-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Time (HH:MM): ");
        LocalTime time = LocalTime.parse(scanner.nextLine());

        LocalDateTime dueDate = LocalDateTime.of(date, time);

        Priority priority = null;
        int p;

        do {
            System.out.println("Choose Priority:");
            System.out.println("1. LOW");
            System.out.println("2. MEDIUM");
            System.out.println("3. HIGH");
            System.out.print("Choose: ");

            p = scanner.nextInt();
            scanner.nextLine();

            switch (p) {
                case 1 -> priority = Priority.LOW;
                case 2 -> priority = Priority.MEDIUM;
                case 3 -> priority = Priority.HIGH;
                default -> System.out.println("Invalid choice!");
            }
        } while (p < 1 || p > 3);

        assignments.add(new Assignment(title, description, dueDate, priority));
        System.out.println("Assignment added!");
    }

    // DISPLAY
    public void simpleDisplay() {
        System.out.println(title + " | " + priority + " | " + dueDate.toLocalDate() + " " + dueDate.toLocalTime() + " | " + status );
    }

    public void fullDisplay() {
        System.out.println("Title       : " + title);
        System.out.println("Description : " + description);
        System.out.println("Priority    : " + priority);
        System.out.println("Status      : " + status);
        System.out.println("Due Date    : " + dueDate);
        System.out.println("----------------------");
    }

    public LocalDateTime getDueDate() {
        return dueDate;
    }

    public Status getStatus() {
        return status;
    }
}