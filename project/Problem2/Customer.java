public class Customer {
    private String ID;
    private String name;
    private String num;

    public Customer(String ID, String name, String num) {
        this.ID = ID;
        this.name = name;
        this.num = num;
    }

    public String getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getNum() {
        return num;
    }

    @Override
    public String toString() {
        return "ID: " + ID + " | Name: " + name + " | Phone: " + num;
    }



}