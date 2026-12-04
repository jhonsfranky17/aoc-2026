import java.io.*;

public class FoggyForest {

    public static void main(String args[]) {
        String filePath = "./input.txt";
        String outputFilePath = "./output.txt";

        Character[][] grid = new Character[141][141];

        try (BufferedReader br = new BufferedReader(new FileReader(filePath));
                BufferedWriter bw = new BufferedWriter(new FileWriter(outputFilePath))) {
            String line;
            int row = 0;
            // Read the input file and populate the grid
            while ((line = br.readLine()) != null) {
                int col = 0;
                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);
                    grid[row][col] = ch;
                    col++;
                }
                row++;
            }
            // Count the number of squares in the grid
            int count = 0;
            for (int i = 0; i < grid.length; i++) {
                for (int j = 0; j < grid[i].length; j++) {
                    if (grid[i][j] == '#') { // first tree
                        for (int k = j + 1; k < grid[i].length; k++) {
                            if (grid[i][k] == '#') { // second tree
                                int diff = k - j; // distance between the two trees
                                // check if the other two corners are also trees
                                if (i + diff < grid.length && grid[i + diff][j] == '#' && grid[i + diff][k] == '#') {
                                    count++;
                                }
                            }
                        }
                    }
                }
            }
            // Write the count to the output file
            System.out.println("Part 1 count: " + count);
            bw.write("Part 1 count: " + count);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}