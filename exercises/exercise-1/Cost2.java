// Antreas Patsiantos - ID1018 exercise

public class Cost2 {

    public static void main(String[] args) {

        java.util.Scanner in = new java.util.Scanner(System.in);
        in.useLocale(java.util.Locale.US);

        System.out.print("books:");
        int books = in.nextInt();
        System.out.println();

        System.out.print("price:");
        double price = in.nextDouble();
        System.out.println();

        double cost = books * price;
        System.out.println("cost:" + cost);
    }
}
