import java.io.*;
import java.util.*;

public class DustyShed {

    public static void main(String args[]) {
        String filePath = "./input.txt";
        String outputFilePath = "./output.txt";
        HashMap<Integer, Integer> map = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath));
                BufferedWriter bw = new BufferedWriter(new FileWriter(outputFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                int id = Integer.parseInt(line);
                map.put(id, map.getOrDefault(id, 0) + 1);
            }
            List<Map.Entry<Integer, Integer>> list = new ArrayList<>(map.entrySet());
            int part1 = frequency(list, true);
            int part2 = frequency(list, false);
            System.out.println("The product of the three most frequent IDs is: " + part1);
            System.out.println("The product of the three least frequent IDs is: " + part2);
            bw.write("The product of the three most frequent IDs is: " + part1 + "\n");
            bw.write("The product of the three least frequent IDs is: " + part2 + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int frequency(List<Map.Entry<Integer, Integer>> list, boolean mostFrequent) {
        if (mostFrequent) {
            list.sort((a, b) -> b.getValue().compareTo(a.getValue()));
        } else {
            list.sort((a, b) -> a.getValue().compareTo(b.getValue()));
        }
        return productOfIDs(list, 3);
    }

    public static int productOfIDs(List<Map.Entry<Integer, Integer>> list, int count) {
        int product = 1;
        for (int i = 0; i < count && i < list.size(); i++) {
            product *= list.get(i).getKey();
        }
        return product;
    }
}