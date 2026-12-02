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
            list.sort((a, b) -> b.getValue().compareTo(a.getValue()));
            int result = 1;
            for (int i = 0; i < 3 && i < list.size(); i++) {
                result *= list.get(i).getKey();
            }
            System.out.println("The product of the three most frequent IDs is: " + result);
            bw.write("The product of the three most frequent IDs is: " + result + "\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}