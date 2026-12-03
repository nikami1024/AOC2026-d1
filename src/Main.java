import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!\n");

        String fileLine;
        String[] inputArray = new String[2015]; // 2015 for full input
        int indx = 0;
        int[] inputArrayInt = new int[2015]; // 2015 for full input
        HashMap<Integer, Integer> counterTable = new HashMap<>();
        int idMult = 1;

        // read from file
        try (BufferedReader reader = new BufferedReader(new FileReader("input-1.txt")))
        {
            fileLine = reader.readLine();
            while (fileLine != null)
            {
                //System.out.println(fileLine);
                inputArray[indx] = fileLine;

                fileLine = reader.readLine();
                indx++;
            }
        }
        catch (IOException e)
        {
            System.out.println(e.getMessage());
        }

        // convert string values to int
        for (int i = 0; i < inputArray.length; i++) {
            // System.out.println(inputArray[i]);
            inputArrayInt[i] = Integer.parseInt(inputArray[i]);
        }

        // System.out.println("\n==============\n");

        // for (int j : inputArrayInt) {
        //    System.out.println(j);
        // }

        System.out.println("\n==============\n");

        // counting unique values
        for (int x : inputArrayInt) {
            counterTable.merge(x, 1, Integer::sum);
        }

        System.out.println(counterTable.toString());

        // sorting by count of entries max -> min
        List<Map.Entry<Integer, Integer>> entries = new ArrayList<>(counterTable.entrySet());
        entries.sort(
                Comparator.<Map.Entry<Integer, Integer>>comparingInt(Map.Entry::getValue).reversed()
                        .thenComparingInt(Map.Entry::getKey)   // тай-брейкер: меньшее число выше
        );

        // cutting top 3 often values
        List<Integer> top3 = entries.stream()
                .limit(3)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

        System.out.println(top3);

        System.out.println("\n==============\n");

        // calculating multiplayer of top 3 entries
        for (int i = 0; i < top3.size(); i++) {
            idMult = idMult * top3.get(i);
        }

        System.out.println(idMult);
    }
}