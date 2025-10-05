import java.util.Scanner;
void main() {
    Scanner in = new Scanner(System.in);
    int age = 0;
    String trash = "";

    System.out.print("Enter your age: ");
    if (in.hasNextInt()) {
        age = in.nextInt();
        in.nextLine();

        if (age >= 21) {
            System.out.println("You get a wrist band.");
        }

    } else {
        trash = in.nextLine();
        System.out.println("You entered: " + trash);
        System.out.println("Please run the program again and enter a valid age.");
    }
}
