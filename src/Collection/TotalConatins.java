package Collection;

public class TotalConatins {
    public static void main(String[] args) {
        String in = "MMMISSSIIIISSSPIII";

        int countM = 0;
        int countI = 0;
        int countS = 0;
        int countP = 0;

        for (char c :in.toCharArray()) {
            if (c == 'M' || c == 'm') {
                countM++;
            } else if (c == 'I' || c == 'i') {
                countI++;
            }else if (c == 'S' || c == 's') {
                countS++;
            }else if (c == 'P' || c == 'p') {
                countP++;
                }

        }
        System.out.println("M: " + countM +"\nI: " + countI + "\nS: " + countS + " \nP: " + countP);
    }
}
