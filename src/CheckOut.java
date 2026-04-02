import java.util.Scanner;

public class CheckOut
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        double total = 0;
        boolean more;

        do
        {
            double price = SafeInput.getRangedDouble(in, "Enter item price", 0.50, 99.99);
            total += price;

            more = SafeInput.getYNConfirm(in, "Add another item?");
        }
        while(more);

        System.out.printf("\nTotal: $%.2f\n", total);
    }
}