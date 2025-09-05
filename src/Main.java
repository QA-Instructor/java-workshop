import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//        System.out.println("Hello World!");
//        This is a comment
//        The below is a method call
//        variables();
//        datatypes();
//        userInput();
//        usingConditionalsA();
//        usingConditionalsB();
//        usingConditionalsC();
//        usingConditionalsD();
//        usingConditionalsE();
//        usingConditionalsF();

//        usingLoopsA();
//        usingLoopsB();
        usingLoopsC();

//        methodWithParameters("Alice");
//        methodWithParameters("Bob");
//        methodWithParameters("Charlotte");

//        String message = methodWithReturnType("David");
//        System.out.println(message.toUpperCase());

//        createObjects();
    }

    public static void variables() {
        System.out.println("Variables are strongly-typed in Java");
        String firstName = "Victoria";
        int luckyNumber = 13;
        double height = 167.64;

        System.out.println("######### Person Details ##########");
        String details = "FirstName: " + firstName +"\nLucky Number: " + luckyNumber + "\nHeight: " + height + "cm";
        System.out.println(details);

//        This works with object types (not primitives) but is not
//        required as Java is a statically-typed language
        System.out.println(firstName.getClass().getName());

    }

    public static void datatypes() {
        System.out.println("There are 8 primitive data types in Java:");
        System.out.println("byte\tStores whole numbers from -128 to 127");
        System.out.println("short\tStores whole numbers from -32,768 to 32,767");
        System.out.println("int\t\tStores whole numbers from -2,147,483,648 to 2,147,483,647");
        System.out.println("long\tStores whole numbers from -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807");
        System.out.println("float\tStores fractional numbers. Sufficient for storing 6 to 7 decimal digits");
        System.out.println("double\tStores fractional numbers. Sufficient for storing 15 to 16 decimal digits");
        System.out.println("boolean\tStores true or false values");
        System.out.println("char\tStores a single character/letter or ASCII values");

        byte myByte = -128;
        short myShort = 30000;
        int myInt = 2000000000;
//      long needs the 'L' suffix
        long myLong = 9000000000000000000L;
//      float needs the 'f' suffix
        float myFloat = 19.99f;
        double myDouble = 62.54862845297132;
//      booleans are true or false
        boolean myBoolean = true;
//      char uses single quotes
        char myChar = '$';

    }
    public static void userInput() {
        // Create a Scanner object
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter username:");

        // Read user input
        String userName = scanner.nextLine();
        // Output user input
        System.out.println("Username is: " + userName);

        System.out.println("Enter lucky number (byte):");
        byte luckyNumber = scanner.nextByte();
        System.out.println("Lucky Number is: " + luckyNumber);
    }

    public static void usingConditionalsA(){
        int examScore = 54;
        int passingScore = 80;

        if (examScore >= passingScore){
            System.out.println("You passed the exam");
        }
        else {
            System.out.println("Better luck next time");
        }
    }

    public static void usingConditionalsB(){
        int examScore = 89;
        int gradeA = 90;
        int gradeB = 80;
        int gradeC = 70;

        if (examScore >= gradeA){
            System.out.println("Awesome! You scored an A Grade");
        }
        else if (examScore >= gradeB){
            System.out.println("Well done. You scored a B Grade");
        }
        else if (examScore >= gradeC){
            System.out.println("You passed and scored a C Grade");
        }
        else {
            System.out.println("You achieved a Grade D in your test");
        }
    }
    public static void usingConditionalsC(){
        // long-hand
        int time = 20;
        if (time < 18) {
            System.out.println("Good day.");
        } else {
            System.out.println("Good evening.");
        }
    }
    public static void usingConditionalsD(){
        // shorthand using the Ternary Operator
        int time = 20;
        String greeting = (time < 18) ? "Good day." : "Good evening.";
        System.out.println(greeting);
    }

    public static void usingConditionalsE(){
        int day = 5;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
        }
    }

    public static void usingConditionalsF(){
        int day = 6;
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Yay! It's the weekend");
                break;
        }
    }
    public static void usingLoopsA(){
        int i = 0;
        while (i < 5) {
            System.out.print(i + " ");
            i++;
        }
    }

    public static void usingLoopsB(){
        System.out.println("\nT-minus");

        int countdown = 10;

        while (countdown > 0) {
            System.out.print(countdown +"\t");
            countdown--;
        }

        System.out.println("Lift Off!!!!!");
    }

    public static void usingLoopsC(){

//    for (statement 1; statement 2; statement 3) {
//      // code block to be executed
//    }
// Statement 1 is executed once before the execution of the code block.
//
// Statement 2 defines the condition for executing the code block.
//
// Statement 3 is executed after every time the code block has been executed.
        System.out.println("Print even numbers starting at 2...");
        for (int i = 2; i <= 10; i = i + 2) {
            System.out.print(i + " ");
        }
    }

    public static void methodWithParameters(String name){
        System.out.println("Hello " + name + "!");
    }

    public static String methodWithReturnType(String name){
        return "Hello " + name + "!";
    }

    public static void createObjects(){
        Car myCar = new Car();
        myCar.make = "BMW";
        myCar.colour = "Black";

        Car yourCar = new Car();
        yourCar.make = "Audi";
        yourCar.colour = "White";

        System.out.println(myCar.colour);
        System.out.println(yourCar.colour);
    }
}