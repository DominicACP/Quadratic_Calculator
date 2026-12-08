import java.text.DecimalFormat;
import java.util.*;
/*This is a quadratic function calculator. It can solve three different ways: Quadratic Equation, Completing the Square, and Factoring.
 * For the Quadratic Equation, it can take in inputs of decimals, fractions, whole numbers, and negative numbers. For the output, it supports all numbers, including imaginary numbers. It also shows how it gets to the solutions.
 * For Completing the Square, it can take in inputs of decimals, fractions, whole numbers, and negative numbers. For the output, it supports all numbers, including imaginary numbers. It also shows how it gets to the solutions.
 * For Factoring, it can take in inputs of whole numbers and checks if there are any whole number factors. It factors out whole numbered primes, but it does not remove negative numbers.
 *
 * For the majority of the code, I used the knowledge I gained from robotics and personal projects. However, there were several things I found on StackOverflow, including Decimal Format, a lot about ArrayLists and Lists,
 * and indexed data types (i.e. int[] and String[]).
 * Everything else I created or figured out myself.
 * Thanks to curtisk, Akhil Babu Korkandi, Naman, and Maroun on StackOverflow, as well as GeeksForGeeks for miscellaneous information on various methods in Java.
 * Links to StackOverflow pages I used:
 * https://stackoverflow.com/questions/21696784/how-to-declare-an-arraylist-with-values
 * https://stackoverflow.com/questions/48090562/adding-a-space-value-to-a-char-in-java
 * https://stackoverflow.com/questions/153724/how-to-round-a-number-to-n-decimal-places-in-java
 * https://stackoverflow.com/questions/2255500/can-i-multiply-strings-in-java-to-repeat-sequences
 * Finished project in 2025.
 */
public class Main {
    /**
     * Global variables
     */
    //Used to lock a solution method in the case of a bad input equation
    public static boolean methodSet = false;
    //Used to store input method in the case of a bad input equation
    public static String solveMethod;
    //Used to factor completely in the method findFactors
    public static List<Integer> primeNumbers = new ArrayList<>(Arrays.asList(-1,-2,-3,-5,-7,-11,-13,-17,-19,-23,-29,-31,-37,-41,-43,-47,-53,-59,-61,-67,-71,-73,-79,-83,-89,-97,
            2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97));
    //Allows rounding to the nth place
    public static DecimalFormat df = new DecimalFormat("#.########");
    //Used to disable unnecessary print statements during testing mode
    public static boolean testMode = false;
    //output array
    public static String[] output = new String[2];
    /**
     * Main Program
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        while (true) {
            //If solution method is unlocked, ask for solution method
            if (!methodSet) {
                System.out.println("What method of solving a quadratic? 'Help' for all options");
                solveMethod = input.nextLine();
                solveMethod = solveMethod.toUpperCase();
            }
            switch (solveMethod) {
                case "HELP" -> {
                    //Prints all the options
                    System.out.println("'Factor' to solve by factoring");
                    System.out.println("'Equation' to solve with the quadratic equation");
                    System.out.println("'Square' to solve by completing the square");
                    System.out.println("'All' to get all the solutions");
                    System.out.println("'Test' to test program");
                    System.out.println();
                }
                case "FACTOR" -> {
                    System.out.println("Enter Quadratic with form ax^2+bx+c: (Whole Numbers)");
                    String quadraticIn = input.nextLine();
                    ArrayList<Character> quad = addToAList(quadraticIn);
                    try {
                        //Converts the a, b, and c terms to lists
                        ArrayList<Character> PreA = getCoefficient(quad, 1);
                        ArrayList<Character> PreB = getCoefficient(quad, 2);
                        ArrayList<Character> PreC = getCoefficient(quad, 3);


                        //Concatenates the lists into a string, then converts them to a number
                        int a = (int) convertToNumber(PreA);
                        int b = (int) convertToNumber(PreB);
                        int c = (int) convertToNumber(PreC);


                        if (a != 0) {
                            //Finds the factors and prints them
                            System.out.println(factor(a, b, c));
                            System.out.println();
                        } else {
                            outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " + " + 0);
                            System.out.println("Division by zero -- change the a term.");
                        }


                    } catch (Exception e) {
                        //If the user hits the enter key, it unlocks methodSet
                        if (quadraticIn.isEmpty()) {
                            methodSet = false;
                        }
                        //Otherwise tells the user that the formula is invalid and locks the method of solving to the current choice.
                        else {
                            System.out.println("Invalid Formula");
                            methodSet = true;
                        }
                    }
                }
                case "EQUATION" -> {
                    System.out.println("Enter Quadratic with form ax^2+bx+c:");
                    String quadraticIn = input.nextLine();
                    ArrayList<Character> quad = addToAList(quadraticIn);
                    System.out.println();
                    try {
                        ArrayList<Character> PreA = getCoefficient(quad, 1);
                        ArrayList<Character> PreB = getCoefficient(quad, 2);
                        ArrayList<Character> PreC = getCoefficient(quad, 3);

                        double a = convertToNumber(PreA);
                        double b = convertToNumber(PreB);
                        double c = convertToNumber(PreC);
                        if (a != 0) {
                            output = solveQuadratic(a, b, c);

                            //If the solutions are the same, it only outputs 1 solution
                            if (!output[0].equals(output[1])) {
                                System.out.println("Solution 1: " + output[0]);
                                System.out.println("Solution 2: " + output[1] + "\n");
                            } else {
                                System.out.println("Solution: " + output[1] + "\n");
                            }
                        } else {
                            outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " + " + Math.abs(4 * a * c));
                            System.out.println("Division by zero -- change the a term.");
                        }


                    } catch (Exception e) {
                        //If the user hits the enter key, it unlocks methodSet
                        if (quadraticIn.isEmpty()) {
                            methodSet = false;
                        }
                        //Otherwise tells the user that the formula is invalid and locks the method of solving to the current choice.
                        else {
                            System.out.println("Invalid Formula");
                            methodSet = true;
                        }
                    }
                }
                case "SQUARE" -> {
                    System.out.println("Enter Quadratic with form ax^2+bx+c:");
                    String quadraticIn = input.nextLine();
                    ArrayList<Character> quad = addToAList(quadraticIn);
                    try {
                        //Converts the a, b, and c terms to lists
                        ArrayList<Character> PreA = getCoefficient(quad, 1);
                        ArrayList<Character> PreB = getCoefficient(quad, 2);
                        ArrayList<Character> PreC = getCoefficient(quad, 3);


                        //Concatenates the lists into a string, then converts them to a number
                        double a = convertToNumber(PreA);
                        double b = convertToNumber(PreB);
                        double c = convertToNumber(PreC);
                        if (a != 0) {
                            output = completeTheSquare(a, b, c);
                            if (!output[0].equals(output[1])) {
                                System.out.println("Solution 1: " + output[0]);
                                System.out.println("Solution 2: " + output[1] + "\n");
                            } else {
                                System.out.println("Solution: " + output[1] + "\n");
                            }
                        } else {
                            outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " + " + Math.abs(4 * a * c));
                            System.out.println("Division by zero -- change the a term.");
                        }
                    } catch (Exception e) {
                        //If the user hits the enter key, it unlocks methodSet
                        if (quadraticIn.isEmpty()) {
                            methodSet = false;
                        }
                        //Otherwise tells the user that the formula is invalid and locks the method of solving to the current choice.
                        else {
                            System.out.println("Invalid Formula");
                            methodSet = true;
                        }
                    }
                }
                case "ALL" -> {
                    System.out.println("Enter Quadratic with form ax^2+bx+c:");
                    String quadraticIn = input.nextLine();
                    ArrayList<Character> quad = addToAList(quadraticIn);
                    System.out.println();
                    try {
                        //Converts the a, b, and c terms to lists
                        ArrayList<Character> PreA = getCoefficient(quad, 1);
                        ArrayList<Character> PreB = getCoefficient(quad, 2);
                        ArrayList<Character> PreC = getCoefficient(quad, 3);


                        //Concatenates the lists into a string, then converts them to a number
                        double a = convertToNumber(PreA);
                        double b = convertToNumber(PreB);
                        double c = convertToNumber(PreC);


                        if (a != 0) {
                            //Finds the two solutions
                            output = solveQuadratic(a, b, c);
                            //If the solutions are the same, it only outputs 1 solution
                            if (!output[0].equals(output[1])) {
                                System.out.println("Quadratic Equation Solution 1: " + output[0]);
                                System.out.println("Quadratic Equation Solution 2: " + output[1]);
                            } else {
                                System.out.println("Quadratic Equation Solution: " + output[1]);
                            }
                            System.out.println();
                            //Finds the two solutions
                            output = completeTheSquare(a, b, c);
                            //If the solutions are the same, it only outputs 1 solution
                            if (!output[0].equals(output[1])) {
                                System.out.println("Completing the Square Solution 1: " + output[0]);
                                System.out.println("Completing the Square Solution 2: " + output[1]);
                            } else {
                                System.out.println("Completing the Square Solution: " + output[1]);
                            }
                            System.out.println();


                            //Checks if the numbers are whole numbers, otherwise it doesn't factor
                            if (a == (int) a && b == (int) b && c == (int) c) {
                                System.out.println("Factors: " + factor((int) a, (int) b, (int) c));
                            } else {
                                System.out.println("No factors found.");
                            }
                            System.out.println();
                        } else {
                            outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " + " + Math.abs(4 * a * c));
                            System.out.println("Division by zero -- change the a term.");
                        }
                    }
                    catch (Exception e) {
                        //If the user hits the enter key, it unlocks methodSet
                        if (quadraticIn.isEmpty()) {
                            methodSet = false;
                        }
                        //Otherwise tells the user that the formula is invalid and locks the method of solving to the current choice.
                        else {
                            System.out.println("Invalid Formula");
                            methodSet = true;
                        }
                    }
                }
                case "TEST" -> {
                    try {
                        System.out.println("Enter Number of Tests:");
                        int quadraticIn = Integer.parseInt(input.nextLine());
                        System.out.println();
                        ArrayList<String> solutions1 = new ArrayList<>();
                        for (int i = 0; i < quadraticIn; i++) {
                            try {
                                ArrayList<Character> quad = addToAList(testInput());
                                testMode = true;
                                //Converts the a, b, and c terms to lists
                                ArrayList<Character> PreA = getCoefficient(quad, 1);
                                ArrayList<Character> PreB = getCoefficient(quad, 2);
                                ArrayList<Character> PreC = getCoefficient(quad, 3);


                                //Concatenates the lists into a string, then converts them to a number
                                double a = convertToNumber(PreA);
                                double b = convertToNumber(PreB);
                                double c = convertToNumber(PreC);


                                if (a != 0) {
                                    //Finds the two solutions
                                    output = solveQuadratic(a, b, c);


                                    //If the solutions are the same, it only outputs 1 solution
                                    if (!output[0].equals(output[1])) {
                                        System.out.println("Quadratic Equation Solution 1: " + output[0]);
                                        System.out.println("Quadratic Equation Solution 2: " + output[1]);
                                    }
                                    else {
                                        System.out.println("Quadratic Equation Solution: " + output[1]);
                                    }
                                    System.out.println();

                                    solutions1.add(output[0]);
                                    solutions1.add(output[1]);

                                    //Finds the two solutions
                                    output = completeTheSquare(a, b, c);
                                    //If the solutions are the same, it only outputs 1 solution
                                    if (!output[0].equals(output[1])) {
                                        System.out.println("Completing the Square Solution 1: " + output[0]);
                                        System.out.println("Completing the Square Solution 2: " + output[1]);
                                    }
                                    else {
                                        System.out.println("Completing the Square Solution: " + output[1]);
                                    }
                                    System.out.println();

                                    solutions1.add(output[0]);
                                    solutions1.add(output[1]);

                                    //Checks if the solutions are unequal and tells the user if they are not equal (Makes Ctrl + F easy)
                                    if (solutions1.indexOf(output[0]) == solutions1.lastIndexOf(output[0])) {
                                        System.out.println("Solutions are not equal.");
                                    }
                                    else if (solutions1.indexOf(output[1]) == solutions1.lastIndexOf(output[1])) {
                                        System.out.println("Solutions are not equal.");
                                    }


                                    //Checks if the numbers are whole numbers, otherwise it doesn't factor
                                    if (a == (int) a && b == (int) b && c == (int) c) {
                                        System.out.println("Factors: " + factor((int) a, (int) b, (int) c));
                                    } else {
                                        System.out.println("No factors found.");
                                    }
                                    System.out.println();


                                }
                                else {
                                    outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " + " + Math.abs(4 * a * c));
                                    System.out.println("Division by zero -- change the a term.");
                                }
                            }
                            catch (Exception e) {
                                //Tells the user that the tested equation threw an error
                                System.out.println("Threw an error");
                            }
                            testMode = false;
                        }
                    }
                    catch (Exception e) {
                        System.out.println("Invalid Formula");
                        methodSet = true;
                    }
                }
            }
            //Reruns or quits program
            if (!solveMethod.equals("HELP")) {
                //Checks if switch case is complete
                if (solveMethod.equals("FACTOR") || solveMethod.equals("EQUATION") || solveMethod.equals("SQUARE") || solveMethod.equals("ALL") || solveMethod.equals("TEST")) {
                    System.out.println("Run again? Yes/No");
                    String runAgain = input.nextLine();
                    runAgain = runAgain.toUpperCase();
                    if (runAgain.equals("NO")) {
                        System.out.println("Exiting program");
                        break;
                    }
                }
                //Throws the user a message if the input is invalid for method input
                else {
                    System.out.println("Invalid input. Please try again.\n");
                }
            }
        }
    }
    /*
     * Universal methods
     */
    private static ArrayList<Character> addToAList(String Input) {
        ArrayList<Character> expression = new ArrayList<>();
        char[] quad = Input.toCharArray();
        //Adds every character to a list
        for (char i : quad) {
            expression.add(i);
        }
        //Removes spaces for cleaner processing later
        int numberOfSpaces = (count(expression, ' '));
        for (int i = 0; i < numberOfSpaces; i++) {
            expression.remove(expression.indexOf(' '));
        }
        return expression;
    }
    private static ArrayList<Character> getCoefficient(ArrayList<Character> input, int term) {
        ArrayList<Character> output = new ArrayList<>();
        if (input.indexOf(input.getLast()) == input.indexOf('x') && term == 3) {
            output.add('+');
            output.add('0');
            return output;
        }

        //adds 1 for a term if there is no coefficient
        if (input.indexOf('x') == 0 && input.indexOf('^') == 1 && term == 1) {
            output.add('1');
            return output;
        } else if ((input.get(input.lastIndexOf('x') - 1).equals('-') || input.get(input.lastIndexOf('x') - 1).equals('+')) && input.indexOf('^') == (input.lastIndexOf('x') + 1) && term == 1) {
            output.add('1');
            return output;
        }
        //Adds every element before the first x
        if (term == 1) {
            if(count(input, 'x') == 2 || (count(input, 'x') == 1 && input.contains('^'))) {
                if (input.indexOf('x') + 1 == input.indexOf('^')) {
                    for (int i = 0; i < input.indexOf('x'); i++) {
                        output.add(input.get(i));
                    }
                } else {
                    for (int i = input.indexOf('x') + 1; i < input.lastIndexOf('x'); i++) {
                        output.add(input.get(i));
                    }
                }
            }else{
                output.add('0');
                return output;
            }
        }
        //Adds every element after '^2' but before the last instance of x
        else if (term == 2) {
            if(count(input, 'x') == 2 || (count(input, 'x') == 1 && !input.contains('^'))) {
                if (input.indexOf('x') + 1 != input.indexOf('^')) {
                    for (int i = 0; i < input.indexOf('x'); i++) {
                        output.add(input.get(i));
                    }
                } else {
                    for (int i = input.indexOf('^') + 2; i < input.lastIndexOf('x'); i++) {
                        output.add(input.get(i));
                    }
                }
            }else{
                output.add('0');
                return output;
            }
        }
        //adds every element after the last instance of x
        else {
            if (input.lastIndexOf('x') + 1 != input.lastIndexOf('^')) {
                for (int i = input.lastIndexOf('x') + 1; i < input.size(); i++) {
                    output.add(input.get(i));
                }
            } else {
                for (int i = input.lastIndexOf('x') + 3; i < input.size(); i++) {
                    output.add(input.get(i));
                }
            }
        }
        //tests if there are multiple elements in the output list
        try {
            char test = output.get(1);
        }
        //Since there is only one element in the list, we can add 1 to the sign to make either 1 or -1
        catch (Exception e) {
            if (output.getFirst() == '+' || output.getFirst() == '-') {
                output.add('1');
            }
        }

        return output;


    }
    private static double convertToNumber(ArrayList<Character> input) {
        String output = "";
        String left = "";
        String right = "";
        boolean negative = false;
        if (count(input, '/') == 1) {
            if (input.contains('+')) {
                input.remove(input.indexOf('+'));
            }
            else if (input.contains('-')) {
                input.remove(input.indexOf('-'));
                negative = true;
            }
            for (int i = 0; i < input.size() - (input.indexOf('/') + 1); i++) {
                left = left + input.get(i);
            }
            System.out.println(left);
            for (int i = input.indexOf('/') + 1; i < input.size(); i++) {
                right = right + input.get(i);
            }
            output = String.valueOf(Double.parseDouble(left) / Double.parseDouble(right));
            if (negative) {
                output = "-" + output;
            } else {
                output = "+" + output;
            }
        } else {
            for (Character character : input) {
                output = output + character;
            }
        }
        return Double.parseDouble(output);
    }
    private static int count(ArrayList<Character> listIn, char item) {
        int number = 0;
        //If the element, i,  of a list is the target element, add number to 1
        for (int i = listIn.size() - 1; i > -1; i--) {
            if (listIn.get(i) == item) {
                number++;
            }
        }
        return number;
    }
    /*
     * Factoring methods
     */
    private static ArrayList<Integer> findFactors(int input) {
        ArrayList<Integer> factors = new ArrayList<>();
        input = Math.abs(input);
        //For every whole number, up to the input number, divide the input by that number. If the resulting number has no remainder, add to the output
        for (int i = 1; i <= input; i++) {
            if (input != 1) {
                if (input % i == 0) {
                    factors.add(i);
                }
            }
            /*
            Solves the issue of the input being 1, because the code relies on the "symmetry" of a list:
            *In [1, 2, 4, 5, 10, 20] (Factors for 20), the pairs of values that multiply to 20 are (1, 20) (2, 10) (4, 5)
            *There is a "symmetry" in this list: [1, 2, 4 | 5, 10, 20], and each pair of values have the same distance from this axis of symmetry.
            *So, I programmed the factoring to take advantage of this, using the values in the proper pairs.
            * However, the number 1 poses a unique issue, as the only factor is 1. Having an odd length, the axis would be along the number 1.
            * This would prove to be a problem for the processing, so I artificially added two 1s for cleaner processing.
             */
            else {
                factors.add(1);
                factors.add(1);
                return factors;
            }
        }
        /*
         * Another issue I encountered with this axis was perfect squares, like 4, 9, 16, and so on.
         * This would leave a list like [1, 2, 4] which, similar to the number 1, ruins the symmetry.
         * This meant that I had to duplicate the middle value, or it would improperly access the list.
         * To fix this, I used division of the length, rounded down, to find the middle value and duplicate
         * it, so that the list would look like [1, 2, 2, 4].
         */
        if (factors.size() % 2 != 0) {
            factors.add(((int) Math.floor((double) factors.size() / 2)), factors.get(((int) Math.floor((double) factors.size() / 2))));
        }
        return factors;
    }
    private static String factor(int a, int b, int c) {
        //Initialized to "No factors found." so that if its value is not updated, it will output this
        String output = "No factors found.";
        ArrayList<Integer> aFactors = findFactors(a);
        ArrayList<Integer> cFactors = findFactors(c);
        Integer[] factoredNumbers = new Integer[4];
        //Finds initial factors
        for (int w = 0; w < cFactors.size(); w++) {
            for (int i = 0; i < aFactors.size(); i++) {
                if (a > 1) {
                    if (((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b && b > 0 && c > 0) {
                        //(+  +)(+  +)
                        factoredNumbers[0] = aFactors.get(i);
                        factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                        factoredNumbers[2] = cFactors.get(w);
                        factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                    } else if (((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b && b < 0 && c > 0) {
                        //(+  -)(+  -)
                        factoredNumbers[0] = aFactors.get(i);
                        factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                        factoredNumbers[2] = -cFactors.get(w);
                        factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                    } else if (((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b) || (((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) && b > 0 && c < 0) {
                        if ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            //(+  +)(+  -)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else {
                            //(+  -)(+  +)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        }
                    } else if (((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) && b < 0 && c < 0) {
                        if ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            //(+  +)(+  +)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else {
                            //(+  -)(+  +)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        }
                    }
                } else if (a == 1) {
                    if (((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b && b > 0 && c > 0) {
                        //(+  +)(+  +)
                        factoredNumbers[0] = aFactors.get(i);
                        factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                        factoredNumbers[2] = cFactors.get(w);
                        factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                    } else if (((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b && b < 0 && c > 0) {
                        //(+  -)(+  -)
                        factoredNumbers[0] = aFactors.get(i);
                        factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                        factoredNumbers[2] = -cFactors.get(w);
                        factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                    } else if (((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b) || (((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) && b > 0 && c < 0) {
                        if ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            //(+  +)(+  -)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else {
                            //(+  -)(+  +)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        }
                    } else if (((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) && b < 0 && c < 0) {
                        if ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            //(+  -)(+  -)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else {
                            //(+  -)(+  +)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        }
                    }
                } else if (a < 0) {
                    if (((((-aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b) || ((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i)))) == b) && b > 0 && c > 0) {
                        if ((((-aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            //(-  +)(+  +)
                            factoredNumbers[0] = -aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        } else {
                            //(+  +)(-  +)
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = -aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        }
                    } else if (((((-aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b) || ((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i)))) == b) && b < 0 && c > 0) {
                        if ((((-aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            factoredNumbers[0] = -aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else {
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = -aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        }
                    } else if ((((((-aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((-aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b)) && b > 0 && c < 0) {
                        if ((((-aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            factoredNumbers[0] = -aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        } else if (((((-aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b)) {
                            factoredNumbers[0] = -aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else if (((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i))))) == b)) {
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = -aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else if (((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i))))) == b)) {
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = -aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        }
                    } else if ((((((-aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((-aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i))))) == b) || ((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b)) && b < 0 && c < 0) {
                        if ((((-aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w))) + (-cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i)))) == b)) {
                            factoredNumbers[0] = -aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = -cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        } else if (((((-aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (aFactors.get((aFactors.size() - 1) - i))))) == b)) {
                            factoredNumbers[0] = -aFactors.get(i);
                            factoredNumbers[1] = aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = cFactors.get(cFactors.size() - 1 - w);
                        } else if (((((aFactors.get(i) * (cFactors.get((cFactors.size() - 1) - w)))) + (-(cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i))))) == b)) {
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = -aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        } else if (((((aFactors.get(i) * (-cFactors.get((cFactors.size() - 1) - w)))) + ((cFactors.get(w) * (-aFactors.get((aFactors.size() - 1) - i))))) == b)) {
                            factoredNumbers[0] = aFactors.get(i);
                            factoredNumbers[1] = -aFactors.get(aFactors.size() - 1 - i);
                            factoredNumbers[2] = cFactors.get(w);
                            factoredNumbers[3] = -cFactors.get(cFactors.size() - 1 - w);
                        }
                    }
                }
            }
        }
        if (factoredNumbers[0] != null && factoredNumbers[1] != null){
            if (factoredNumbers[0] * factoredNumbers[1] != a || factoredNumbers[2] * factoredNumbers[3] != c) {
                factoredNumbers[0] = null;
                factoredNumbers[1] = null;
                factoredNumbers[2] = null;
                factoredNumbers[3] = null;
            }
        }

        //Checks to see if it is factored completely
        try {
            ArrayList<Integer> fullyFactoredNumbers = new ArrayList<>();
            if (factoredNumbers[0] != null && factoredNumbers[1] != null) {
                for (int i = 0; i < 5; i++) {
                    for (Integer primeNumber : primeNumbers) {
                        if (factoredNumbers[0] % primeNumber == 0 && factoredNumbers[2] % primeNumber == 0 && factoredNumbers[0] / primeNumber > 0) {
                            factoredNumbers[0] = factoredNumbers[0] / primeNumber;
                            factoredNumbers[2] = factoredNumbers[2] / primeNumber;
                            fullyFactoredNumbers.add(primeNumber);
                        }
                        if (factoredNumbers[1] % primeNumber == 0 && factoredNumbers[3] % primeNumber == 0 && factoredNumbers[1] / primeNumber > 0) {
                            factoredNumbers[1] = factoredNumbers[1] / primeNumber;
                            factoredNumbers[3] = factoredNumbers[3] / primeNumber;
                            fullyFactoredNumbers.add(primeNumber);
                        }
                    }
                }
                if (factoredNumbers[0] != 1 && factoredNumbers[1] != 1) {
                    if (factoredNumbers[0] < 0) {
                        output = "(-" + Math.abs(factoredNumbers[0]) + "x";
                    } else {
                        output = "(" + factoredNumbers[0] + "x";
                    }
                    if (factoredNumbers[2] > 0) {
                        output = output + " + " + factoredNumbers[2] + ")(";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[2]) + ")(";
                    }


                    if (factoredNumbers[1] > 0) {
                        output = output + factoredNumbers[1] + "x";
                    } else {
                        output = output + "-" + Math.abs(factoredNumbers[1]) + "x";
                    }


                    if (factoredNumbers[3] > 0) {
                        output = output + " + " + factoredNumbers[3] + ")";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[3]) + ")";
                    }
                } else if (factoredNumbers[0] != 1) {
                    if (factoredNumbers[0] < 0) {
                        output = "(-" + Math.abs(factoredNumbers[0]) + "x";
                    } else {
                        output = "(" + factoredNumbers[0] + "x";
                    }


                    if (factoredNumbers[2] > 0) {
                        output = output + " + " + factoredNumbers[2] + ")(";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[2]) + ")(";
                    }
                    output = output + "x";
                    if (factoredNumbers[3] > 0) {
                        output = output + " + " + factoredNumbers[3] + ")";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[3]) + ")";
                    }
                } else if (factoredNumbers[1] != 1) {
                    output = "(" + "x";
                    if (factoredNumbers[2] > 0) {
                        output = output + " + " + factoredNumbers[2] + ")(";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[2]) + ")(";
                    }
                    if (factoredNumbers[1] > 0) {
                        output = output + factoredNumbers[1] + "x";
                    } else {
                        output = output + "-" + Math.abs(factoredNumbers[1]) + "x";
                    }
                    if (factoredNumbers[3] > 0) {
                        output = output + " + " + factoredNumbers[3] + ")";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[3]) + ")";
                    }
                } else if (factoredNumbers[0] == 1 && factoredNumbers[1] == 1) {
                    output = "(" + "x";
                    if (factoredNumbers[2] > 0) {
                        output = output + " + " + factoredNumbers[2] + ")(";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[2]) + ")(";
                    }
                    output = output + "x";
                    if (factoredNumbers[3] > 0) {
                        output = output + " + " + factoredNumbers[3] + ")";
                    } else {
                        output = output + " - " + Math.abs(factoredNumbers[3]) + ")";
                    }
                }
            }
            String aTerm = "";
            String bTerm = "";
            String cTerm = "";
            int factoredOut = 1;
            if (!fullyFactoredNumbers.isEmpty()) {
                for (Integer fullyFactoredNumber : fullyFactoredNumbers) {
                    factoredOut = factoredOut * fullyFactoredNumber;
                }
                if (output != "No factors found." && factoredOut != -1) {
                    output = factoredOut + output;
                } else if (output != "No factors found." && factoredOut == -1) {
                    output = "-" + output;
                }
            }
            else if (output.equals("No factors found.")) {
                for (int i = 0; i < 5; i++) {
                    for (int primeNumber : primeNumbers) {
                        if (a % primeNumber == 0 && b % primeNumber == 0 && c % primeNumber == 0 && a / primeNumber > 0) {
                            a = a / primeNumber;
                            b = b / primeNumber;
                            c = c / primeNumber;
                            factoredOut = factoredOut * primeNumber;
                        }
                    }
                }
                aTerm = String.valueOf(a);
                String factoredOutString = String.valueOf(factoredOut);
                if (!aTerm.equals("")) {
                    if ((factoredOutString.equals("-1") || factoredOutString.equals("1")) && c != 0) {
                        output = "No factors found.";
                    }
                    else {
                        if (b == 1 && c != 0) {
                            bTerm = "+ ";
                        } else if (b == 1 && c == 0) {
                            bTerm = "+ 1";
                        } else if (b >= 0) {
                            bTerm = "+ " + b;
                        } else {
                            bTerm = "- " + Math.abs(b);
                        }
                        if (c >= 0) {
                            cTerm = "+ " + c;
                        }
                        else {
                            cTerm = "- " + Math.abs(c);
                        }
                        if (c != 0) {
                            if (a != 1) {
                                output = factoredOutString + "(" + aTerm + "x^2 " + bTerm + "x " + cTerm + ")";
                            } else {
                                output = factoredOutString + "(" + "x^2 " + bTerm + "x " + cTerm + ")";
                            }
                        }
                        else {
                            if(!factoredOutString.equals("1")) {
                                if(!factoredOutString.equals("-1")) {
                                    if (a != 1) {
                                        output = factoredOutString + "x(" + aTerm + "x " + bTerm + ")";
                                    } else {
                                        output = factoredOutString + "x(" + "x " + bTerm + ")";
                                    }
                                }else{
                                    if (a != 1) {
                                        output = "-x(" + aTerm + "x " + bTerm + ")";
                                    } else {
                                        output = "-x(" + "x " + bTerm + ")";
                                    }
                                }
                            }else{
                                if (a != 1) {
                                    output = "x(" + aTerm + "x " + bTerm + ")";
                                } else {
                                    output = "x(" + "x " + bTerm + ")";
                                }
                            }
                        }
                    }
                }
            }


        }
        catch (Exception e) {
            return output;
        }
        return output;
    }
    /*
     * Quadratic equation methods
     */
    private static String[] solveQuadratic(double a, double b, double c) {
        double discriminant = (b * b) - (4 * a * c);
        double vertex = (-b) / (2 * a);
        double imaginaryDiscriminant = (Math.sqrt(Math.abs(discriminant)));
        boolean imaginary = false;
        double[] solution = new double[2];
        //If the program is not testing, show path to solution
        if (!testMode) {
            //If there are more than two solutions, display how to solve those solutions
            if (discriminant != 0) {
                //Shows the solution path if b is positive
                if (b > 0) {
                    //Shows the discriminant simplification
                    outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " - " + (4 * a * c));
                    outputSolutionQuadratic(a, "-" + b + " ± √" + ((b * b) - (4 * a * c)));
                    if (((b * b) - (4 * a * c)) >= 0) {
                        //Real solutions
                        outputSolutionQuadratic(a, "-" + b + " ± " + Math.sqrt(((b * b) - (4 * a * c))));
                        //Solution 1
                        System.out.println(("\nSolution 1:"));
                        outputSolutionQuadratic(a, "-" + b + " + " + Math.sqrt(((b * b) - (4 * a * c))));
                        outputSolutionQuadratic(a, String.valueOf(b + Math.sqrt(((b * b) - (4 * a * c)))));
                        //Solution 2
                        System.out.println("\nSolution 2:");
                        outputSolutionQuadratic(a, "-" + b + " - " + Math.sqrt(((b * b) - (4 * a * c))));
                        outputSolutionQuadratic(a, String.valueOf(-b - Math.sqrt(((b * b) - (4 * a * c)))));
                    } else {
                        //Imaginary solution
                        outputSolutionQuadratic(a, "-" + b + " ± " + Math.sqrt(Math.abs((b * b) - (4 * a * c))) + "i");
                    }
                }
                //Shows the solution path if b is negative
                else {
                    //Shows the discriminant simplification
                    outputSolutionQuadratic(a, -b + " ± √" + (b * b) + " - " + (4 * a * c));
                    outputSolutionQuadratic(a, -b + " ± √" + ((b * b) - (4 * a * c)));
                    if (((b * b) - (4 * a * c)) >= 0) {
                        //Real solutions
                        outputSolutionQuadratic(a, -b + " ± " + Math.sqrt(((b * b) - (4 * a * c))));
                        //Solution 1
                        System.out.println("\nSolution 1:");
                        outputSolutionQuadratic(a, -b + " + " + Math.sqrt(((b * b) - (4 * a * c))));
                        outputSolutionQuadratic(a, String.valueOf(-b + Math.sqrt(((b * b) - (4 * a * c)))));
                        //Solution 2
                        System.out.println("\nSolution 2:");
                        outputSolutionQuadratic(a, -b + " - " + Math.sqrt(((b * b) - (4 * a * c))));
                        outputSolutionQuadratic(a, String.valueOf(-b - Math.sqrt(((b * b) - (4 * a * c)))));
                    } else {
                        //Imaginary solution
                        outputSolutionQuadratic(a, -b + " ± " + Math.sqrt(Math.abs((b * b) - (4 * a * c))) + "i");
                    }
                }
            }
            //Shows the one solution
            else {
                if (b > 0) {
                    //Discriminant simplification
                    outputSolutionQuadratic(a, "-" + b + " ± √" + (b * b) + " - " + (4 * a * c));
                    outputSolutionQuadratic(a, "-" + b + " ± √" + ((b * b) - (4 * a * c)));
                    if (((b * b) - (4 * a * c)) >= 0) {
                        //Real solutions
                        outputSolutionQuadratic(a, "-" + b + " ± " + Math.sqrt(((b * b) - (4 * a * c))));
                        System.out.println(("\nSolution:"));
                        outputSolutionQuadratic(a, "-" + b + " + " + Math.sqrt(((b * b) - (4 * a * c))));
                        outputSolutionQuadratic(a, String.valueOf(-b + Math.sqrt(((b * b) - (4 * a * c)))));
                    } else {
                        //Imaginary solution
                        outputSolutionQuadratic(a, "-" + b + " ± " + Math.sqrt(Math.abs((b * b) - (4 * a * c))) + "i");
                    }
                } else {
                    //Discriminant simplification
                    outputSolutionQuadratic(a, -b + " ± √" + (b * b) + " - " + (4 * a * c));
                    outputSolutionQuadratic(a, -b + " ± √" + ((b * b) - (4 * a * c)));
                    if (((b * b) - (4 * a * c)) >= 0) {
                        //Shows real solutions
                        outputSolutionQuadratic(a, -b + " ± " + Math.sqrt(((b * b) - (4 * a * c))));
                        System.out.println("\nSolution: ");
                        outputSolutionQuadratic(a, -b + " + " + Math.sqrt(((b * b) - (4 * a * c))));
                        outputSolutionQuadratic(a, String.valueOf(-b + Math.sqrt(((b * b) - (4 * a * c)))));
                    } else {
                        //Imaginary solution
                        outputSolutionQuadratic(a, -b + " ± " + Math.sqrt(Math.abs((b * b) - (4 * a * c))) + "i");
                    }
                }
            }
        }
        //Converts the vertex from something like 4.0 to 4
        if (vertex == (int) vertex) {
            vertex = Integer.parseInt(String.valueOf((int) vertex));
        }
        //Checks if the solutions will be imaginary
        if (discriminant < 0) {
            imaginary = true;
        }
        //Splits into the two solution paths depending on if the solution is negative
        if (!imaginary) {
            //Real solutions
            solution[0] = (((-b) + Math.sqrt(discriminant))) / (2 * a);
            solution[1] = (((-b) - Math.sqrt(discriminant))) / (2 * a);
        } else {
            //If the vertex is zero, do not show it
            if (vertex != 0) {
                if ((imaginaryDiscriminant / (2 * a)) != (int) (imaginaryDiscriminant / (2 * a))) {
                    //If the discriminant is not a whole number, assign solutions
                    output[0] = df.format(vertex) + "+" + df.format(Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                    output[1] = df.format(vertex) + "-" + df.format(Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                } else if ((int) (imaginaryDiscriminant / (2 * a)) != 1 && (int) (imaginaryDiscriminant / (2 * a)) != -1) {
                    //If the discriminant is a number like 4.0, convert it to 4 for user's convenience
                    output[0] = df.format(vertex) + "+" + (int) (Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                    output[1] = df.format(vertex) + "-" + (int) (Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                } else {
                    //If the imaginary discriminant is 1 or -1, do not show it
                    output[0] = df.format(vertex) + "+" + "i";
                    output[1] = df.format(vertex) + "-" + "i";
                }
            } else {
                if ((imaginaryDiscriminant / (2 * a)) != ((int) (imaginaryDiscriminant / (2 * a)))) {
                    //If the discriminant is not a whole number, assign solutions
                    output[0] = "+" + df.format(Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                    output[1] = "-" + df.format(Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                } else if ((int) (imaginaryDiscriminant / (2 * a)) != 1 && (int) (imaginaryDiscriminant / (2 * a)) != -1) {
                    //If the discriminant is a number like 4.0, convert it to 4 for user's convenience
                    output[0] = "+" + (int) (Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                    output[1] = "-" + (int) (Math.abs(-(imaginaryDiscriminant / (2 * a)))) + "i";
                } else {
                    //If the imaginary discriminant is 1 or -1, do not show it
                    output[0] = "+" + "i";
                    output[1] = "-" + "i";
                }
            }
            return output;
        }


        //Formats the decimal values to the nth place
        solution[0] = Double.parseDouble(df.format(solution[0]));
        solution[1] = Double.parseDouble(df.format(solution[1]));


        //Adds to the output, converts to a string with ""
        output[0] = solution[0] + "";
        output[1] = solution[1] + "";


        //Re-formats to the integers after formatting
        if (solution[0] == (int) solution[0]) {
            output[0] = String.valueOf((int) solution[0]);
        }
        //Re-formats to the integers after formatting
        if (solution[1] == (int) solution[1]) {
            output[1] = String.valueOf((int) solution[1]);
        }


        return output;
    }
    private static void outputSolutionQuadratic(double a, String numerator) {
        //This method generates the dashes that divide the numerator in the denominator in the solve quadratic method
        ArrayList<Character> numeratorList = addToAList(numerator);
        ArrayList<Character> denominatorList = addToAList((2 * a) + "");
        /*
         *One thing that I found was that an error would be thrown when the numerator list was smaller than the denominator list.
         * What would happen is the repeat value that generated the proper amount of dashes would be negative.
         * To fix this, the if statement checks to see if the value will be negative, and otherwise it relies instead on the larger list (denominator)
         * to generate the proper amount of dashes.
         */
        if (((int) ((0.49 * (numeratorList.size())) - Math.floor((float) denominatorList.size() / 2))) < 0) {
            //Prints the numerator with spaces in front of it to center it
            System.out.println((" ".repeat((int) ((0.49 * (denominatorList.size())) - Math.floor((float) numeratorList.size() / 2)))) + numerator);
            //Prints the dashes separating the numerator and denominator
            System.out.println(("-".repeat(denominatorList.size() + 1)));
            //Prints denominator
            System.out.println((2 * a) + "\n");
        } else {
            //Prints numerator
            System.out.println(numerator);
            //Prints the dashes between numerator and denominator
            System.out.println(("-".repeat(numeratorList.size() + 1)));
            //Prints spaces in front of the denominator to center it
            System.out.println((" ".repeat((int) ((0.49 * (numeratorList.size())) - Math.floor((float) denominatorList.size() / 2)))) + (2 * a) + "\n");
        }
    }
    /*
     * Completing the square methods
     */
    private static String[] completeTheSquare(double a, double b, double c) {
        double square;
        //Checks if it will result in an imaginary number or not
        boolean cImaginary = false;

        String aTerm;
        String bTerm;
        String cTerm;
        //Defines the displayed a term for the solution
        if (a < 0) {
            aTerm = "-" + df.format(Math.abs(a)) + "x^2";
        } else {
            aTerm = df.format(a) + "x^2";
        }
        //Defines the displayed b term for the solution
        if (b < 0) {
            bTerm = "-" + df.format(Math.abs(b)) + "x";
        } else if (b == 0) {
            bTerm = "+" + df.format(b) + "x";
        } else {
            bTerm = "";
        }
        //Defines the displayed c term for the solution
        if (c < 0) {
            cTerm = "-" + df.format(Math.abs(c));
        } else {
            cTerm = "+" + df.format(c);
        }

        //Displays initial quadratic equation if the program is not testing
        if (!testMode) {
            System.out.println((aTerm) + (bTerm) + (cTerm) + " = 0");
        }

        //Gets the x^2 coefficient to 1
        if (a != 1) {
            b = b / a;
            c = c / a;
            a = 1;
            //Defines the displayed a term as x^2
            aTerm = "x^2";
            //Defines the displayed b term for the solution
            if (b < 0) {
                bTerm = "- " + df.format(Math.abs(b)) + "x";
            } else if (b > 0) {
                bTerm = "+ " + df.format(b) + "x";
            } else {
                bTerm = "";
            }
            //Defines the displayed c term for the solution
            if (c < 0) {
                cTerm = "- " + df.format(Math.abs(c));
            } else {
                cTerm = "+ " + df.format(c);
            }
            //Displays the new quadratic if the program is not testing
            if (!testMode) {
                System.out.println((aTerm) + " " + (bTerm) + " " + (cTerm) + " = 0");
            }
        }
        //"Moves" the c term to the other side of the equation
        c = -c;
        //Creates the square out of the b term so that the quadratic can be factored
        if (b != 0) {
            square = (b / 2) * (b / 2);
        } else {
            square = 0;
        }
        //Defines the displayed c term for the solution
        if (c < 0) {
            cTerm = "- " + df.format(Math.abs(c));
        } else {
            cTerm = df.format(Math.abs(c));
        }
        //Adds the square to both side of the equation
        c = c + square;

        //Displays the new equation with the square
        if (square > 0 && !testMode) {
            System.out.println((aTerm) + " " + (bTerm) + " + " + df.format(square) + " = " + (cTerm) + " + " + df.format(square));
            System.out.println(aTerm + " " + bTerm + " + " + df.format(square) + " = " + df.format(c));
        }
        //Takes the square root of the square term to factor the quadratic
        square = Math.sqrt(square);
        //Checks if c is negative, showing whether it will result in an imaginary number or real number
        if (c >= 0) {
            //If b is negative, the factored quadratic will be (x - [number])^2, otherwise (x + [number])^2
            if (!testMode) {
                if (b > 0) {
                    //Displays factored equation
                    System.out.println("(x + " + (df.format(square)) + ")^2 = " + (df.format(c)));
                    //Displays simplified equation with an isolated x
                    System.out.println("x" + " = ±" + (df.format(Math.sqrt(c))) + " - " + (df.format(square)));
                } else if (b < 0) {
                    //Displays factored equation
                    System.out.println("(x - " + (df.format(square)) + ")^2 = ±" + (df.format((c))));
                    //Displays simplified equation with an isolated x
                    System.out.println("x" + " = ±" + (df.format(Math.sqrt(c))) + " + " + (df.format(square)));
                } else {
                    //Displays factored equation
                    System.out.println("(x)^2 = " + (df.format(c)));
                    //Displays simplified equation with an isolated x
                    System.out.println("x" + " = ±" + (df.format(Math.sqrt(c))));
                }
            }
            //Takes the square root of the c term for the final output
            c = Math.sqrt(c);
        } else {
            if (!testMode) {
                if (Math.sqrt(Math.abs(c)) != 1) {
                    if (b > 0) {
                        //Displays factored equation
                        System.out.println("(x + " + (df.format(square)) + ")^2 = " + (df.format(((c)))));
                        //Shows final imaginary and real parts
                        System.out.println("(x + " + (df.format(square)) + ") = ±" + (df.format(Math.sqrt(Math.abs(c)))) + "i");
                    } else if (b < 0) {
                        //Displays factored equation
                        System.out.println("(x - " + (df.format(square)) + ")^2 = " + (df.format((c))));
                        //Shows the simplified equation
                        System.out.println("(x - " + (df.format(square)) + ") = ±" + (df.format(Math.sqrt(Math.abs(c)))) + "i");
                    } else {
                        //Displays factored equation
                        System.out.println("x^2 = " + (df.format((c))));
                        //Shows the simplified equation
                        System.out.println("x = ±" + (df.format(Math.sqrt(Math.abs(c)))) + "i");
                    }
                } else {
                    if (b > 0) {
                        //Displays factored equation
                        System.out.println("(x + " + (df.format(square)) + ")^2 = " + (df.format(((c)))));
                        //Shows final imaginary and real parts
                        System.out.println("(x + " + (df.format(square)) + ") = ±" + "i");
                    } else if (b < 0) {
                        //Displays factored equation
                        System.out.println("(x - " + (df.format(square)) + ")^2 = " + (df.format((c))));
                        //Shows the simplified equation
                        System.out.println("(x - " + (df.format(square)) + ") = ±" + "i");
                    } else {
                        //Displays factored equation
                        System.out.println("x^2 = " + (df.format((c))));
                        //Shows the simplified equation
                        System.out.println("x = ±" + (df.format(Math.sqrt(Math.abs(c)))) + "i");
                    }
                }
            }
            //Takes the square root of c for final display
            c = Math.sqrt(Math.abs(c));
            //Notates that the result is imaginary
            cImaginary = true;
            if (!testMode) {
                if (Math.abs(c) != 1) {
                    if (b < 0) {
                        //Shows final real and imaginary parts
                        System.out.println("x = ±" + (df.format((Math.abs(c)))) + "i + " + (df.format(square)));
                    } else if (b > 0) {
                        //Shows final real and imaginary parts
                        System.out.println("x = ±" + (df.format((Math.abs(c)))) + "i - " + (df.format(square)));
                    }
                } else {
                    if (b < 0) {
                        //Shows final real and imaginary parts
                        System.out.println("x = ±" + "i + " + (df.format(square)));
                    } else if (b > 0) {
                        //Shows final real and imaginary parts
                        System.out.println("x = ±" + "i - " + (df.format(square)));
                    }
                }
            }
        }

        if (b < 0) {
            //Gets the negative of the square term because it moved to the other side of the equation
            square = -square;
        }

        if (!cImaginary) {
            //Sets the output to the real numbers
            output[0] = String.valueOf((df.format(-square + c)));
            output[1] = String.valueOf((df.format(-square - c)));
        } else {
            if (c != 1) {
                //Sets the output to the imaginary parts
                if (square != 0) {
                    output[0] = df.format(-square) + "+" + df.format(c) + "i";
                    output[1] = df.format(-square) + "-" + df.format(c) + "i";
                } else {
                    output[0] = "+" + df.format(c) + "i";
                    output[1] = "-" + df.format(c) + "i";
                }
            } else {
                //Sets the output to the imaginary parts
                if (square != 0) {
                    output[0] = df.format(-square) + "+" + "i";
                    output[1] = df.format(-square) + "-" + "i";
                } else {
                    output[0] = "+" + "i";
                    output[1] = "-" + "i";
                }
            }
        }

        if (!cImaginary) {
            //Converts a number, like 4.0, to 4 for cleaner displays
            if (Double.parseDouble(output[0]) == (int) Double.parseDouble(output[0])) {
                output[0] = String.valueOf((int) Double.parseDouble(output[0]));
            }
            if (Double.parseDouble(output[1]) == (int) Double.parseDouble(output[1])) {
                output[1] = String.valueOf((int) Double.parseDouble(output[1]));
            }
        }

        return output;
    }
    /*
     * Used to test the program
     */
    private static String testInput() {
        Random rand = new Random();
        int min = -30;
        int max = 30;
        System.out.println("Generated numbers are within " + min + " to " + max);
        String r1 = String.valueOf(rand.nextInt(min, max + 1));
        String r2 = String.valueOf(rand.nextInt(min, max + 1));
        String r3 = String.valueOf(rand.nextInt(min, max + 1));

        if (Integer.parseInt(r1) > 0) {
            r1 = "+" + r1;
        }
        if (Integer.parseInt(r2) > 0) {
            r2 = "+" + r2;
        }
        if (Integer.parseInt(r3) > 0) {
            r3 = "+" + r3;
        }

        System.out.println(r1 + "x^2" + r2 + "x" + r3 + "\n");
        return (r1 + "x^2" + r2 + "x" + r3);
    }
}