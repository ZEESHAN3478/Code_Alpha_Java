import java.util.Scanner;

public class EmotionRecogination {

    public static String predictEmotion(double pitch, double energy, double tempo) {

        if (pitch > 200 && energy > 70) {
            return "Happy";
        }
        else if (pitch < 120 && energy < 40) {
            return "Sad";
        }
        else if (energy > 80 && tempo > 120) {
            return "Angry";
        }
        else {
            return "Neutral";
        }
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== Emotion Recognition from Speech ===");

        System.out.print("Enter Pitch Value: ");
        double pitch = input.nextDouble();

        System.out.print("Enter Energy Value: ");
        double energy = input.nextDouble();

        System.out.print("Enter Tempo: ");
        double tempo = input.nextDouble();

        String emotion = predictEmotion(pitch, energy, tempo);

        System.out.println("Detected Emotion: " + emotion);
    }
}