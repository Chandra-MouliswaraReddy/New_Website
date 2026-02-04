package Inheritance1;

public class Admin1 extends Developer1{

public void manage()
{
    super.read();
    write();
    System.out.println("Manage Code");
}

public void read()
{
    System.out.println("Admin read code");
}
}


