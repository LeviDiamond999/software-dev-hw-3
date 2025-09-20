import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);  

    //P1: This one only prints 0-9, can you fix it so it prints 1-10?
    /* 
        System.out.println("Problem 1");
        for (int i = 0; i <= 10; i++){
            System.out.println(i);
                }
        */
    //P2: Ask the user for a number. Create a loop to find the factorial of it
        //(factorial = X!, X being the user input, Factorials are every digit before X multiplied together)
        /* 
        Scanner sc = new Scanner(System.in);
        System.out.println("Problem 2");
        System.out.println("Enter a number and I will tell you the factorial: ");
        int input = sc.nextInt();

        int factorial = 1;
        //here's a hint
        for (int l = 1; l <= input ; l++){
        factorial *= l;

        }
        System.out.println(factorial);
    */
        //P3: Ask the user for a number, and then add together every OTHER digit (starting from 1)
        /* 
        System.out.println("Problem 3");
        System.out.println("Enter a number and I will tell you the sum of every other number: ");
        int input2 = sc.nextInt();
        int sum = 0;
        for (int k = 1; k <= input2 ; k+=2){
            sum = sum + k;
            }
            System.out.println(sum);
        //No hint! what do you need to complete this task?
        */

        //P4: Why does this loop never stop!
        //what can you do to break out of the loop after it prints once?
        /* 
        System.out.println("Problem 4");
        boolean run = true;
        while (run == true){
            System.out.println("I printed once!");
            run = false;
        }
        // it never stops because run is always equal to true so it never stops running
        */

        //P5: Take a string from the user and print them the reverse!
        /* 
        System.out.println("Problem 5");
        String input = sc.nextLine();

        String reverse = "";
        for (int i = input.length()-1; i>=0; i-=1)
        {
            reverse = reverse + input.charAt(i);
        }
        System.out.println(reverse);
       
       */
       
        System.out.println("Problem 6 type out a random word"); //prompts user to input a string
        String in = sc.nextLine(); //collects string

        for (int w = 0 ; w < in.length(); w++) //w=0 starts the string printing with the first element. 
        //w < in.length() will keep printing the letters of the string until the length of the string is no longer smaller than w.
        //w++ moves onto the next element in increments of 1.
        {
            System.out.println(in.charAt(w));
            //in.charAt(w) is whatever the string is split by each element
        }

        }

    }