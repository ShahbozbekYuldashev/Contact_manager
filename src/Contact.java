public class Contact {
    private String name;
    private String surname;
    private String phoneNumber;
    private String email;


    public Contact(String name, String surname, String phoneNumber, String email) {

        if (!isValidName(name)) {
            throw new IllegalArgumentException("❌ Ism faqat harflardan iborat bo‘lishi kerak va bo‘sh bo‘lmasin!");
        }
        if (!isValidSurname(surname)) {
            throw new IllegalArgumentException("❌ Familiya faqat harflardan iborat bo‘lishi kerak va bo‘sh bo‘lmasin!");
        }
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("❌ Telefon raqami +998 bilan boshlanishi va 13 ta belgidan iborat bo‘lishi kerak! (masalan: +998901234567)");
        }
        if (!isValidEmail(email)) {
            throw new IllegalArgumentException("❌ Email formati noto‘g‘ri!");
        }

        this.name = name;
        this.surname = surname;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    private boolean isValidName(String name) {
        return name != null && name.matches("^[A-Za-z\\s'-]+$");
    }

    private boolean isValidSurname(String surname) {
        return surname != null && surname.matches("^[A-Za-z\\s'-]+$");
    }

    private boolean isValidPhone(String phone) {
        return phone != null && phone.matches("^\\+998\\d{9}$");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w._%+-]+@[\\w.-]+\\.[A-Za-z]{2,}$");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Surname: " + surname + ", Phone: " + phoneNumber + ", Email: " + email;
    }
}
