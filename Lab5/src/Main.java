//650610865 Aphitsara Dongkhamfu

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();

        User john = new User("John", 1954, today.getMonthValue(), today.getDayOfMonth());
        System.out.println(john.getInfo());
        System.out.println(john.getBirthdayGreeting());

        Admin nicolas = new Admin("Nicolas", 1964, today.getMonthValue(), today.getDayOfMonth());
        System.out.println(nicolas.getInfo(true));
        System.out.println(nicolas.getBirthdayGreeting());

    }
}
