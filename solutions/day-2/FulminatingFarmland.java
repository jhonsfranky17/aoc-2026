import java.io.*;
import java.util.*;

public class FulminatingFarmland {

    public static void main(String args[]) {
        String filePath = "./input.txt";
        String outputFilePath = "./output.txt";

        HashMap<Character, Integer> wayPoints = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath));
                BufferedWriter bw = new BufferedWriter(new FileWriter(outputFilePath))) {
            String instructions = br.readLine();
            int length = instructions.length();
            int totalDistance = 0;
            char currentPosition = 'r';

            wayPoints.put('r', 1);
            wayPoints.put('o', 2);
            wayPoints.put('y', 3);
            wayPoints.put('g', 4);
            wayPoints.put('b', 5);
            wayPoints.put('v', 6);

            for (int i = 0; i < length; i++) {
                char nextPosition = instructions.charAt(i);
                int distance = (wayPoints.get(nextPosition) - wayPoints.get(currentPosition) + 6) % 6;

                if (distance == 0) {
                    distance = 6;
                }

                totalDistance += distance;
                currentPosition = nextPosition;

            }
            bw.write(String.valueOf(totalDistance));
            System.out.println("Total distance: " + totalDistance);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}