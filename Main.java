import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("Java Quiz");

        // Question 1
        System.out.println("1. Java is a ?");
        System.out.println("a) Animal");
        System.out.println("b) Programming Language");
        System.out.println("c) Car");
        String ans1 = sc.nextLine();

        if(ans1.equals("b")) {
            score++;
        }

        // Question 2
        System.out.println("2. Which keyword is used for class?");
        System.out.println("a) class");
        System.out.println("b) int");
        System.out.println("c) public");
        String ans2 = sc.nextLine();

        if(ans2.equals("a")) {
            score++;
        }

        // Question 3
        System.out.println("3. Java was developed by?");
        System.out.println("a) Microsoft");
        System.out.println("b) Sun Microsystems");
        System.out.println("c) Google");
        String ans3 = sc.nextLine();

        if(ans3.equals("b")) {
            score++;
        }

        // Question 4
        System.out.println("4. Which symbol is used to end statement in Java?");
        System.out.println("a) :");
        System.out.println("b) ;");
        System.out.println("c) ,");
        String ans4 = sc.nextLine();

        if(ans4.equals("b")) {
            score++;
        }

        // Question 5
        System.out.println("5. Which method is main method?");
        System.out.println("a) start()");
        System.out.println("b) run()");
        System.out.println("c) main()");
        String ans5 = sc.nextLine();

        if(ans5.equals("c")) {
            score++;
        }

        // Question 6
        System.out.println("6. Java is platform?");
        System.out.println("a) Independent");
        System.out.println("b) Dependent");
        System.out.println("c) None");
        String ans6 = sc.nextLine();

        if(ans6.equals("a")) {
            score++;
        }

        // Question 7
        System.out.println("7. Which keyword is used to print?");
        System.out.println("a) System.out.println");
        System.out.println("b) scan");
        System.out.println("c) input");
        String ans7 = sc.nextLine();

        if(ans7.equals("a")) {
            score++;
        }

        // Question 8
        System.out.println("8. Which data type stores numbers?");
        System.out.println("a) int");
        System.out.println("b) String");
        System.out.println("c) boolean");
        String ans8 = sc.nextLine();

        if(ans8.equals("a")) {
            score++;
        }

        System.out.println("Your Score = " + score + "/8");
    }
}
