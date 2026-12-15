package lesson6.task2;

public class Main {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "+79001234567");
        phoneBook.add("Петров", "+79001112233");
        phoneBook.add("Иванов", "+79007654321");

        phoneBook.get("Иванов");
    }
}
