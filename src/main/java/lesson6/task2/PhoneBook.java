package lesson6.task2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PhoneBook {
    private Map<String, List<String>> phoneBook = new HashMap<>();

    public void add(String surname, String phone) {
        if (phoneBook.containsKey(surname)) {
            List<String> phones = phoneBook.get(surname);
            phones.add(phone);
        } else {
            List<String> phones = new ArrayList<>();
            phones.add(phone);
            phoneBook.put(surname, phones);
        }
    }

    public void get(String surname) {
        if (phoneBook.containsKey(surname)) {
            List<String> phones = phoneBook.get(surname);
            for (int i = 0; i < phones.size(); i++) {
                System.out.println(phones.get(i));
            }
        } else {
            System.out.println("Фамилия не найдена");
        }
    }
}

