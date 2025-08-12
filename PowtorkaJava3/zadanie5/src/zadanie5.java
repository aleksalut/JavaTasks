public class zadanie5 {

private String name;
private double salary;
private String hireDate;
private HomeAddress homeAddress;


public zadanie5(String name, double salary, String hireDate, HomeAddress homeAddress){
    this.name = name;
    this.salary = salary;
    this.hireDate = hireDate;
    this.homeAddress = homeAddress;
}
public zadanie5(String name, String hireDate, HomeAddress homeAddress){
    this.name = name;
    this.salary = 3000.0;
    this.hireDate = hireDate;
    this.homeAddress = homeAddress;
}
    public String getInfo() {
        return name + " | wypłata: " + salary + " zł | zatrudniony: " + hireDate +
                " | adres: " + homeAddress.getFullAddress();
    }
    public void setNewAddress(HomeAddress newAddress) {
        this.homeAddress = newAddress;
    }

    public void raiseSalary(double byPercent) {
        salary += salary * (byPercent / 100);
    }
}

class HomeAddress {
    private String street;
    private String city;

    public HomeAddress(String street, String city) {
        this.street = street;
        this.city = city;
    }

    public String getFullAddress() {
        return street + ", " + city;
    }
}


