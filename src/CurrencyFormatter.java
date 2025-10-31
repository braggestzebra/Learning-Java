import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.Scanner;

public class CurrencyFormatter {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("Please enter the amount to be paid in $");
        Double payment = in.nextDouble();
        in.close();
        double IndianRupee = payment * 75.00;
        double Yen = payment * 110.00;
        double Euro = payment * 100.00;
        double NepaleseRupee = payment * 90.00;
//        NumberFormat.getCurrencyInstance(Locale.INDIA);//this is static method
//        NumberFormat.getCurrencyInstance(Locale.CHINA);
//        NumberFormat.getCurrencyInstance(Locale.FRANCE);
//        NumberFormat.getCurrencyInstance(Locale.GERMANY);

        String USD = NumberFormat.getCurrencyInstance(Locale.US).format(payment);
        String INR = NumberFormat.getCurrencyInstance(new Locale("en", "IN")).format(IndianRupee);
        String CHN = NumberFormat.getCurrencyInstance(Locale.CHINA).format(Yen);
        String FRA = NumberFormat.getCurrencyInstance(Locale.FRANCE).format(Euro);
        String NEP = NumberFormat.getCurrencyInstance(new Locale("ne","NP")).format(NepaleseRupee);

        System.out.println("The USD is  "+ USD);
        System.out.println("The Indian Rupee is  "+ INR);
        System.out.println("The YEN is  "+ CHN);
        System.out.println("The Euro is  "+ FRA);
        System.out.println("The Nepalese Rupee is  "+ NEP);

    }
}
