import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        List list = new List();

        while (true) {

            System.out.println("\n1 add");
            System.out.println("2 add by index");
            System.out.println("3 remove");
            System.out.println("4 get");
            System.out.println("5 size");
            System.out.println("6 capacity");
            System.out.println("7 print");
            System.out.println("8 exit");

            int c = sc.nextInt();

            if (c == 1) {

                System.out.print("value: ");
                int v = sc.nextInt();

                list.add(v);
            }

            else if (c == 2) {

                System.out.print("index: ");
                int i = sc.nextInt();

                System.out.print("value: ");
                int v = sc.nextInt();

                list.addAt(i, v);
            }

            else if (c == 3) {

                System.out.print("index: ");
                int i = sc.nextInt();

                list.remove(i);
            }

            else if (c == 4) {

                System.out.print("index: ");
                int i = sc.nextInt();

                System.out.println("value: " + list.get(i));
            }

            else if (c == 5) {
                System.out.println("size: " + list.getSize());
            }

            else if (c == 6) {
                System.out.println("capacity: " + list.getCapacity());
            }

            else if (c == 7) {
                list.print();
            }

            else if (c == 8) {
                break;
            }

            else {
                System.out.println("wrong");
            }
        }
    }
}