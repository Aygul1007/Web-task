// task1 import java.util.ArrayList; import java.util.Scanner; import
java.util.InputMismatchException;

public class Student { public static void main(String[] args){ ArrayList
Studentlist=new ArrayList<>();

        Studentlist.add("Aysel");
        Studentlist.add("Hemid");
        Studentlist.add("Elmar");
        Studentlist.add("Ahu");
        Studentlist.add("Zeyneb");

        Scanner input= new Scanner(System.in);

        try{
            System.out.print("Enter the index: ");
            int index=input.nextInt();
            System.out.println("Result: "+Studentlist.get(index));
        } catch (IndexOutOfBoundsException e){
            System.out.println("No such index.Please,try again.");
        }catch (InputMismatchException e){
            System.out.println("Please enter the valid number");
        }
    }

}

//task2 import java.util.ArrayList;

public class Average{ public static void main(String[] args) {

        String[] data = {"12", "7", "abc", "20", "3.5", "9"};

        ArrayList<Integer> reqemler = new ArrayList<>();

        int cem = 0;

        for (String value : data) {

            try {
                int reqem = Integer.parseInt(value);

                reqemler.add(reqem);
                cem += reqem;

            } catch (NumberFormatException e) {
                System.out.println("Skipped: " + value);
            }
        }

        double average = (double) cem / reqemler.size();

        System.out.println("List: " + reqemler);
        System.out.println("Sum: " + cem);
        System.out.println("Average: " + average);
    }

}

//task3 import java.util.HashMap;

public class NPhone {

    static HashMap<String, String> pBook = new HashMap<>();

    public static String fPhone(String name) {

        if (pBook.containsKey(name)) {
            return pBook.get(name);
        } else {
            throw new IllegalArgumentException("Contact not found: " + name);
        }
    }

    public static void main(String[] args) {

        pBook.put("Aylin", "050-555-45-54");
        pBook.put("Leyla", "055-443-45-00");
        pBook.put("Nuriye", "070-223-65-67");
        pBook.put("Nise", "077-129-00-87");

        try {
            System.out.println("Aylin: " + fPhone("Aylin"));

            System.out.println("Murad: " + fPhone("Murad"));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

}
