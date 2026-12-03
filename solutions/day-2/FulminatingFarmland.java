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
            int totalMaximumDistance = 0;

            wayPoints.put('r', 1);
            wayPoints.put('o', 2);
            wayPoints.put('y', 3);
            wayPoints.put('g', 4);
            wayPoints.put('b', 5);
            wayPoints.put('v', 6);

            // part1 : find the total distance traveled
            totalDistance = calculateDistance(instructions, wayPoints);
            bw.write(String.valueOf(totalDistance) + "\n");
            System.out.println("Total distance: " + totalDistance);

            // part2 : rearrange the instructions to maximize the distance traveled
            // example : vrvbvg -> rvvvbg
            String rearrangedOrder = "rvbgyo";
            StringBuilder rearrangedInstructions = new StringBuilder();
            for (char c : rearrangedOrder.toCharArray()) {
                int count = 0;
                for (int i = 0; i < length; i++) {
                    if (instructions.charAt(i) == c) {
                        count++;
                    }
                }
                for (int i = 0; i < count; i++) {
                    rearrangedInstructions.append(c);
                }
            }
            totalMaximumDistance = calculateDistance(rearrangedInstructions.toString(), wayPoints);
            bw.write(String.valueOf(totalMaximumDistance));
            System.out.println("Total maximum distance: " + totalMaximumDistance);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int calculateDistance(String instructions, HashMap<Character, Integer> wayPoints) {
        int length = instructions.length();
        int totalDistance = 0;
        char currentPosition = 'r';
        for (int i = 0; i < length; i++) {
            char nextPosition = instructions.charAt(i);
            int distance = (wayPoints.get(nextPosition) - wayPoints.get(currentPosition) + 6) % 6;
            if (distance == 0) {
                distance = 6;
            }
            totalDistance += distance;
            currentPosition = nextPosition;

        }
        return totalDistance;
    }

}