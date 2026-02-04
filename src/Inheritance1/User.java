package Inheritance1;

public class User {
    public static void main(String[] args) {
        Guest1 guest = new Guest1();
        guest.read();

        Developer1 dev = new Developer1();
        dev.read();
        dev.write();

        Admin1 admin = new Admin1();
        admin.read();
        admin.write();
        admin.manage();

    }
}
