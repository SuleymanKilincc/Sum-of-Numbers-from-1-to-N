import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a;
        System.out.println("please enter a number");
        a = input.nextInt();

        int i = 1;
        int total = 0;
        while (i <= a) {
            total = total + i;
            i += 1;
        }
        System.out.println(total);

    }
}
