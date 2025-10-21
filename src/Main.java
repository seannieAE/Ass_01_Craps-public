import java.util.Random;
public class Main {
    public static void main(String[] args) {
        Random rnd = new Random();

        int sumDie = 1;
        int rollNum =0;

        int die1 = rnd.nextInt(6) + 1;
        int die2 = rnd.nextInt(6) + 1;

        System.out.println("Roll Die1 Die2 Sum");
        while (die1 != die2) {
            rollNum++;
            die1 = rnd.nextInt(1, 6);
            die2 = rnd.nextInt(1, 6);
            sumDie = die1 + die2;
            System.out.printf("%4d %3d %3d %3d \n", rollNum, die1, die2, sumDie);
        }if (sumDie == 2 && sumDie == 3 && sumDie == 12) {
            rollNum++;
            die1 = rnd.nextInt(1, 6);
            die2 = rnd.nextInt(1, 6);
            sumDie=die1+die2;
            System.out.printf("%4d %3d %3d %3d \n", rollNum, die1, die2, sumDie);
        }

        else if (sumDie == 7 && sumDie == 11) {
            rollNum++;
            die1 = rnd.nextInt(1, 6);
            die2 = rnd.nextInt(1, 6);
            sumDie=die1+die2;

            System.out.printf("%4d %3d %3d %3d \n", rollNum, die1, die2, sumDie);
            System.out.println("Natural");
        } else {
            rollNum++;
            die1 = rnd.nextInt(1, 6);
            die2 = rnd.nextInt(1, 6);
            sumDie=die1+die2;

            System.out.println("Now make subsequent rolls");
            System.out.printf("%4d %3d %3d %3d \n", rollNum, die1, die2, sumDie);

            if (sumDie == 7) {
                System.out.println("Got a seven, lost");
            } else {
                System.out.println("Made point, won ");
            }
        }


        System.out.println("Play again");
    }
}




