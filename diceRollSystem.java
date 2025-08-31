import java.util.*;
public class diceRollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int numOfDice;
        int total = 0;
        System.out.println("enter the number of dice to roll");
        numOfDice = sc.nextInt();
        if(numOfDice > 0) {
            for(int i = 1 ; i <= numOfDice; i ++) {
                int roll = random.nextInt(1,7);
                printRoll(roll);
                System.out.println("you rolled " + roll);
                total += roll;
            }
            System.out.println("total" + total);

        }
        else {
            System.out.println("dice nuber to be rolled cannot be less than zero");
        }


    }
    static void printRoll(int roll) {
        String dice1 = """
               ---------
              |         |
              |     •   |
              |         |
               ---------

                """;
                String dice2 = """
                        -------
                        |•     |
                        |      |
                        |    • |
                        -------
                        """;
                        String dice3 = """
                                ---------
                                | •     |
                                |   •   |
                                |     • |
                                ---------
                                """;
                                String dice4 = """
                                --------
                                |•     •|
                                |       |
                                |•     •|
                                --------        
                                        """;
                                        String dice5 = """
                                                -------
                                                | •     •|
                                                |    •   |
                                                | •     •|
                                                """;
                                                String dice6 = """
                                                        --------
                                                        |•      •|
                                                        |•      •|
                                                        |•      •|
                                                        --------
                                                        """;
                                                        switch(roll) {
                                                            case 1 -> System.out.println(dice1);
                                                            case 2 -> System.out.println(dice2);
                                                            case 3 -> System.out.println(dice3);
                                                            case 4 -> System.out.println(dice4);
                                                            case 5 -> System.out.println(dice5);
                                                            case 6 -> System.out.println(dice6);
                                                            default -> System.out.println("invalid roll");

                                                        }


    }
}

