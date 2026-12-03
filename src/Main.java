import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!\n");

        String fileLine;
        String[] inputArray = new String[21]; // 2015 for full input
        int indx = 0;
        int[] inputArrayInt = new int[21]; // 2015 for full input
        HashMap<Integer, Integer> counterTable = new HashMap<>();
        int idMult = 1;

        try (BufferedReader reader = new BufferedReader(new FileReader("input-test.txt")))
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

        for (int i = 0; i < inputArray.length; i++) {
            // System.out.println(inputArray[i]);
            inputArrayInt[i] = Integer.parseInt(inputArray[i]);
        }

        System.out.println("==============\n");

        for (int i = 0; i < inputArrayInt.length; i++) {
            System.out.println(inputArrayInt[i]);
        }

        System.out.println("==============\n");




    }
}