import java.util.*;

class Portfolio {
    String name;
    String email;
    String phone;
    List<String> skills;
    List<String> achievements;

    Portfolio(String name, String email, String phone, List<String> skills, List<String> achievements) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.skills = skills;
        this.achievements = achievements;
    }
}

public class PortfolioApp {

    static Scanner sc = new Scanner(System.in);
    static List<Portfolio> portfolioList = new ArrayList<>();

    // Validate Email
    public static boolean validateEmail(String email) {
        return email.contains("@") && email.indexOf("@") > 0;
    }

    // Validate Phone (digits only)
    public static boolean validatePhone(String phone) {
        return phone.matches("\\d+");
    }

    // Convert comma-separated input to trimmed list
    public static List<String> parseList(String input) {
        String[] arr = input.split(",");
        List<String> list = new ArrayList<>();
        for (String s : arr) {
            list.add(s.trim());
        }
        return list;
    }

    // Add a new portfolio
    public static void addPortfolio() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = sc.nextLine();
            if (validateEmail(email)) break;
            System.out.println("Invalid email! Must contain '@'. Try again.");
        }

        String phone;
        while (true) {
            System.out.print("Enter Phone: ");
            phone = sc.nextLine();
            if (validatePhone(phone)) break;
            System.out.println("Invalid phone! Digits only.");
        }

        System.out.print("Enter Skills (comma-separated): ");
        List<String> skills = parseList(sc.nextLine());

        System.out.print("Enter Achievements (comma-separated): ");
        List<String> achievements = parseList(sc.nextLine());

        portfolioList.add(new Portfolio(name, email, phone, skills, achievements));

        System.out.println("\nPortfolio Added Successfully!\n");
    }

    // Display all portfolios
    public static void displayAllPortfolios() {
        if (portfolioList.isEmpty()) {
            System.out.println("No portfolios available.\n");
            return;
        }

        int count = 1;
        for (Portfolio p : portfolioList) {
            System.out.println("----- Portfolio #" + count + " -----");
            System.out.println("Name: " + p.name);
            System.out.println("Email: " + p.email);
            System.out.println("Phone: " + p.phone);

            System.out.println("Skills:");
            for (String s : p.skills) {
                System.out.println(" - " + s);
            }

            System.out.println("Achievements:");
            for (String a : p.achievements) {
                System.out.println(" - " + a);
            }
            System.out.println();
            count++;
        }
    }

    // MAIN MENU
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n------ PERSONAL PORTFOLIO SYSTEM ------");
            System.out.println("1. Add New Portfolio");
            System.out.println("2. View All Portfolios");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice;

            // prevent crashing if user enters letters
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid number! Try again.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    addPortfolio();
                    break;

                case 2:
                    displayAllPortfolios();
                    break;

                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.\n");
            }
        }
    }
}
