package sem2advancejava;

record Student8(int id, String name) {
    public void show() {
        System.out.println("inside record");
    }
}

public class encp {

    public static void main(String[] args) {

        Student8 s1 = new Student8(1, "ram");

        System.out.println(s1.id() + " " + s1.name());
        s1.show();
    }
}