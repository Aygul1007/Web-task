//Task1 student
public class Student {
    String name;
    String faculty;
    double grade;

    public void showInfo() {
        System.out.println("Ad: " + name);
        System.out.println("Fakulte: " + faculty);
        System.out.println("Qiymet: " + grade);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Ali";
        s1.faculty = "CS";
        s1.grade = 85.5;

        s1.showInfo();
    }
}

public class Product {
    String name;
    int quantity;
    double unit_price;
    boolean in_stock;

    public void showInfo() {
        System.out.println("Ad: " + name);
        System.out.println("Miqdar: " + quantity);
        System.out.println("Qiymet: " + unit_price);
        System.out.println("Stokda var mi?: " + in_stock);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.name = "Phone";
        s1.quantity = 5;
        s1.unit_price = 800;
        s1.in_stock = true;

        s1.showInfo();
    }
}

public class deyer {

    public static void main(String[] args) {
        double deyer = 7.9;
        int castdeyer = (int) deyer;
        System.out.println(castdeyer);

        int rounddeyer = (int) Math.round(deyer);
        System.out.println(rounddeyer);
        //round etdikde deyer en yaxin olduqu tam edede cevrilir amma int etdikde ise yalniz double-daki deyerin tam hissesini goturur.
    }
}

//part3
public class Predict {

    public static void main(String[] args) {
        byte a = (byte) 130;
        System.out.println(a);
    }
}

task 3.1
public class Seconds {

    public static void main(String[] args) {
        int seconds = 4000;
        int hours = seconds / 3600;
        int rseconds = seconds % 3600;
        int minutes = rseconds / 60;
        int seconds2 = rseconds % 60;
        System.out.println("Saat: " + hours);
        System.out.println("Deqiqe: " + minutes);
        System.out.println("Saniye: " + seconds2);
    }
}

task 3.2
public class Temperature {

    public static void main(String[] args) {
        double C = 37.0;
        double Ftrue = C * 9.0 / 5.0 + 32;
        double Ffalse = C * (9 / 5) + 32;
        System.out.println("Farenheyt duzgun: " + Ffalse);
    }
}

task 3.3
public class Calculate {

    public static void main(String[] args) {
        int result = 10 - 2 * 3 + 8 / 4 % 3;
        System.out.println("netice: " + result);
    }
}
