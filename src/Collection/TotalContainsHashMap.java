package Collection;

import java.util.HashMap;
import java.util.Map;

public class TotalContainsHashMap {
    public static void main(String[] args) {
        String input = "MMMISSSIIIISSSPIII";
        Map<Character, Integer> countMap = new HashMap<>();

        for (char c : input.toCharArray()) { // Converts the input string into a character array and loops through each character
            if (c == 'M' || c == 'I' || c == 'S' || c == 'P') {
                countMap.put(c, countMap.getOrDefault(c, 0) + 1);
            }

        }
        for (char c: new char[]{'M','I','S','P'}) {
            System.out.println(c + " " + countMap.getOrDefault(c, 0));
        }
    }
}
