import java.util.Scanner;

public class Main {
    private static Scanner scanner =  new Scanner(System.in);
    private static ContactManager contactManager = new ContactManager();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== 📱 CONTACT MANAGER =====");
            System.out.println("1. Yangi kontakt yaratish");
            System.out.println("2. Kontaktlarni ko'rish");
            System.out.println("3. Kontaktlarni izlash");
            System.out.println("4. Kontaktni o'chirish");
            System.out.println("0. Dasturdan chiqish");
            System.out.print("Buyruqni kiriting: ");
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Noto‘g‘ri! Iltimos raqam kiriting.");
                continue;
            }

            switch (choice) {
                case 1 -> addContact();
                case 2 -> displayContacts();
                case 3 -> searchContact();
                case 4 -> deleteContac();
                case 0 -> {
                    System.out.println("👋 Dastur tugadi. Xayr!");
                    return;
                }
                default -> {
                    System.out.println("❌ Iltimos, 0-4 oralig‘ida tanlang!");
                }
            }
        }
    }

    private static void addContact() {
        System.out.print("Ism: ");
        String name = scanner.nextLine();
        System.out.print("Familiya: ");
        String surname = scanner.nextLine();
        System.out.print("Telefon raqam: ");
        String phoneNumber = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();

        try {
            Contact contact = new Contact(name, surname, phoneNumber, email);
            contactManager.addContact(contact);
        } catch (IllegalArgumentException e) {
            System.out.println("⚠️ Xatolik: " + e.getMessage());
            System.out.println("↩️ Iltimos, ma'lumotlarni to‘g‘ri kiriting!");
        }
    }

    private static void displayContacts() {
        contactManager.displayContacts();
    }

    private static void searchContact() {
        System.out.print("Qidirilayotgan ism: ");
        String name = scanner.nextLine();
        contactManager.searchContacts(name);
    }

    private static void deleteContac() {
        System.out.print("O'chiriladigan kontakt nomi: ");
        String name = scanner.nextLine();
        contactManager.deleteContact(name);
    }
}
