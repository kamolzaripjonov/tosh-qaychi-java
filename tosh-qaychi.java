import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"tosh", "qaychi", "qogoz"};
        System.out.print("Tosh, Qaychi yoki Qogoz kiriting: ");
        String userChoice = scanner.next().toLowerCase();
        String computerChoice = choices[random.nextInt(3)];

        System.out.println("Kompyuter tanladi: " + computerChoice);

        if (userChoice.equals(computerChoice)) {
            System.out.println("Durrang!");
        } else if (
            (userChoice.equals("tosh") && computerChoice.equals("qaychi")) ||
            (userChoice.equals("qaychi") && computerChoice.equals("qogoz")) ||
            (userChoice.equals("qogoz") && computerChoice.equals("tosh"))
        ) {
            System.out.println("Siz yutdingiz!");
        } else {
            System.out.println("Siz yutqazdingiz!");
        }
    }
}

