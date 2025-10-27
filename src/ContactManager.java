import java.util.ArrayList;
import java.io.*;

public class ContactManager {
    private ArrayList<Contact> contacts;
    private static final String FILE_NAME = "contacts.txt";

    public ContactManager() {
        contacts = new ArrayList<>();
        loadContactsFromFile();
    }

    public void addContact(Contact contact) {
        contacts.add(contact);
        System.out.println("✅ Kontakt qo'shildi: " + contact.getName());
        saveContactsToFile();
    }

    public void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("📭 Kontaktlar mavjud emas.");
        } else {
            System.out.println("\n📇 Kontaktlar ro'yxati:");
            for (Contact contact : contacts) {
                System.out.println("---------------------------");
                System.out.println(contact.toString());
                System.out.println("---------------------------");
            }
        }
    }

    public void searchContacts(String name) {
        boolean flag = false;
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                System.out.println("✅ Topildi:");
                System.out.println(contact.toString());
                flag = true;
                break;
            }
        }
        if (!flag) {
            System.out.println("❌ Bunday ismli kontakt topilmadi: " + name);
        }
    }

    public void deleteContact(String name) {
        boolean removed = false;
        for (Contact contact : contacts) {
            if (contact.getName().equalsIgnoreCase(name)) {
                contacts.remove(contact);
                System.out.println("🗑️ Kontakt o‘chirildi: " + name);
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("❌ Bunday ismli kontakt topilmadi: " + name);
        }
    }

    private void saveContactsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Contact contact : contacts) {
                writer.println(contact.getName() + " ," + contact.getSurname() + " ," + contact.getPhoneNumber() + " ," + contact.getEmail());
            }
        } catch (IOException e) {
            System.out.println("⚠️ Faylga yozishda xatolik: " + e.getMessage());
        }
    }

    private void loadContactsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    try {
                        Contact contact = new Contact(parts[0].trim(), parts[1].trim(), parts[2].trim(),  parts[3].trim());
                        contacts.add(contact);
                    } catch (IllegalArgumentException e) {
                        System.out.println("⚠️ Fayldagi kontakt yuklanmadi (noto‘g‘ri maʼlumot): " + e.getMessage());
                    }
                } else {
                    System.out.println("⚠️ Fayldagi satr noto‘g‘ri formatda: " + line);
                }
            }
            System.out.println("📂 Fayldan kontaktlar yuklandi (" + contacts.size() + " ta).");
        } catch (IOException e) {
            System.out.println("⚠️ Faylni o‘qishda xatolik: " + e.getMessage());
        }
    }

}
