package loop;

public class ForEach {
    public static void main(String[] args) {
        int[] number = {10,20,30,10};

        int sum = 0;
        for (int num : number) {
            System.out.println(num);
            sum += num;
        }
        System.out.println("total sum is " + sum);
    }
}
