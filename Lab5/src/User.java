//650610865 Aphitsara Dongkhamfu

import java.time.LocalDate;

public class User {
    protected String name;
    protected LocalDate dob;
    public String getName() {
        return name;
    }
    public void setName(String name) {
        // validate new name is ...
        this.name = name;
    }
    public LocalDate getDob() {
        return dob;
    }
    public void setDob(LocalDate dob) {
        if (LocalDate.now().isAfter(dob))
            this.dob = dob;
        else
            this.dob = LocalDate.now();
    }
    public void setDob(int year, int month, int date){
        LocalDate tmp = LocalDate.of(year, month, date);
        if(LocalDate.now().isAfter(tmp))
            this.dob = tmp;
        else
            this.dob = LocalDate.now();
    }
    public User() {
        this.setName("Unknow");
        this.dob = LocalDate.now();
    }
    public User(String name, int year, int month, int date) {
        this.setName(name);
        this.setDob(year, month, date);
    }
    public String getInfo(){
        return "Name: " + this.name + ", DOB: " + this.dob;
    }
    public boolean isBirthday(){
        LocalDate today = LocalDate.now();
        return today.getMonthValue() == this.dob.getMonthValue()
                && today.getDayOfMonth() == this.dob.getDayOfMonth();
    }
    public String getBirthdayGreeting(){
        if (this.isBirthday()){
            return "Happy birthday " + this.name + "!";
        } else {
            return "It is not " + this.name + "'s birthday today.";
        }
    }

}


