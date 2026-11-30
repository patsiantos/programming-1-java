// Antreas Patsiantos - ID1018 exercise

public class Data2 {

    public static void main(String [] args) throws Exception {

        java.util.Scanner in = new java.util.Scanner(System.in);

        System.out.print ("Month of birth(in text):");
        String month = in.nextLine();

        System.out.println ();

        System.out.print ("Age:");
        int age = in.nextInt();

        java.io.PrintWriter fout = new java.io.PrintWriter("Data2.txt");
        fout.println(age + month);
        fout.flush();

        System.out.println("Check file Data2.txt");
    }
}
