import java.util.Scanner;

public class CreditScoringModel {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Credit Scoring Model ===");

        System.out.print("Enter Monthly Income: ");
        double income = input.nextDouble();

        System.out.print("Enter Total Debt: ");
        double debt = input.nextDouble();

        System.out.print("Enter Payment History Score (0-100): ");
        int paymentHistory = input.nextInt();

        double score = calculateScore(income, debt, paymentHistory);

        System.out.println("Credit Score: " + score);

        if(score >= 0.6)
        {
            System.out.println("Result: Creditworthy (Loan Approved)");
        }
        else
        {
            System.out.println("Result: Not Creditworthy (Loan Rejected)");
        }

    }

    public static double calculateScore(double income, double debt, int paymentHistory)
    {
        double incomeFactor = income / 10000;
        double debtFactor = debt / 10000;
        double paymentFactor = paymentHistory / 100.0;

        double score = (0.5 * incomeFactor) + (0.3 * paymentFactor) - (0.2 * debtFactor);

        return score;
    }
}