import java.util.Scanner;
import java.util.Random;
class ctofconverter {
    void main() {
        Scanner in = new Scanner(System.in);

        double celsius = 0;
        String trash;
        boolean done = false;

        do {
            System.out.print("Enter temperature in Celsius: ");

            if (in.hasNextDouble()) {
                celsius = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("You entered \"" + trash + "\"");
                System.out.println("Please enter a valid number.\n");
            }

        } while (!done);

        double fahrenheit = (celsius * 9 / 5) + 32;

        System.out.println("Temperature in Fahrenheit: " + fahrenheit);

        in.close();
    }
}

class fuelcosts {
    void main() {
        Scanner in = new Scanner(System.in);

        double gallons = 0;
        double mpg = 0;
        double price = 0;

        String trash;
        boolean done = false;

        do {
            System.out.print("Enter gallons of gas in the tak: ");

            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }

        }
        while (!done);
        done = false;
        do {
            System.out.print("Enter fuel efficiency: ");

            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }

        }
        while (!done);
        done = false;
        do {
            System.out.print("Enter price per gallon: ");

            if (in.hasNextDouble()) {
                price = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }

        } while (!done);

        double cost100 = (100 / mpg) * price;
        double distance = gallons * mpg;

        System.out.println();
        System.out.println("Cost to drive 100 miles: $" + cost100);
        System.out.println("Distance with full tank: " + distance + " miles");

        in.close();
    }
}

class rectangleinfo {
    void main() {
        Scanner in = new Scanner(System.in);

        double width = 0;
        double height = 0;

        String trash;
        boolean done = false;

        do {
            System.out.print("enter rectangle width: ");

            if (in.hasNextDouble()) {
                width = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }

        } while (!done);

        done = false;
        do {
            System.out.print("Enter rectangle height: ");

            if (in.hasNextDouble()) {
                height = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Trash input: " + trash);
            }

        } while (!done);

        double area = width * height;
        double perimeter = 2 * (width + height);
        double diagonal = Math.sqrt(width * width + height * height);

        System.out.println();
        System.out.println("Area: " + area);
        System.out.println("Perimeter: " + perimeter);
        System.out.println("Diagonal: lol im bored and this took forever i doubt youll see this" + diagonal);

        in.close();
    }
}
class highorlow {
    void main() {
        Scanner in = new Scanner(System.in);
        Random generator = new Random();

        int randomNumber = generator.nextInt(10) + 1;

        int guess = 0;
        String trash;
        boolean done = false;

        do {

            System.out.print("Guess a nuber from 1 to 10: ");

            if (in.hasNextInt()) {

                guess = in.nextInt();
                in.nextLine();

                if (guess >= 1 && guess <= 10) {
                    done = true;
                } else {
                    System.out.println("Guess must be between 1 and 10.");
                }

            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }

        } while (!done);

        System.out.println("Random number: " + randomNumber);

        if (guess == randomNumber) {
            System.out.println("On the money!");
        } else if (guess < randomNumber) {
            System.out.println("Too low");
        } else {
            System.out.println("Too high");
        }

        in.close();
    }
}
