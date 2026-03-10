import java.util.Scanner;

public class HandwrittenRecognition {

    public static int recognizeDigit(int pixels) {

        if(pixels < 100)
            return 1;
        else if(pixels < 200)
            return 2;
        else if(pixels < 300)
            return 3;
        else
            return 8;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Handwritten Digit Recognition ===");

        System.out.print("Enter pixel intensity sum: ");
        int pixels = input.nextInt();

        int digit = recognizeDigit(pixels);

        System.out.println("Recognized Digit: " + digit);
    }
}