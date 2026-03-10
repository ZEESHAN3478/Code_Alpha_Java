import java.util.Scanner;

public class DiseasePrediction {

    public static String predictDisease(int age, int sugar, int bp) {

        if(sugar > 180 && bp > 140)
            return "High Risk of Diabetes";

        else if(bp > 150)
            return "High Risk of Heart Disease";

        else
            return "Low Risk";
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Disease Prediction System ===");

        System.out.print("Enter Age: ");
        int age = input.nextInt();

        System.out.print("Enter Blood Sugar Level: ");
        int sugar = input.nextInt();

        System.out.print("Enter Blood Pressure: ");
        int bp = input.nextInt();

        String result = predictDisease(age, sugar, bp);

        System.out.println("Prediction Result: " + result);
    }
}