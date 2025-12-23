import java.util.*;
public class madLibsGame {
    public static void main(String[] args) {
        String adjective1,noun,adjective2,adjective3,verb;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an adjective (description): ");
        adjective1 = scanner.nextLine();
        System. out.print("Enter a noun (animal or person): ");
        noun = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adjective2 = scanner.nextLine();
        System.out.print("Enter a verb end with -ing (action): ");
        verb = scanner.nextLine();
        System.out.print("Enter an adjective (description): ");
        adjective3 = scanner.nextLine();
        System.out.println("|Today I went to a " + adjective1 + " zoo. ");
        System.out.println("In an exhibit, I saw a " + noun + ".");
        System.out.println(noun + " was " + adjective2 + " and " + verb + "!");
        System.out.println("I was " + adjective3);
        scanner.close();
    }
}
