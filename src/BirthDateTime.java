import java.util.Scanner;

public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);

        int year = SafeInput.getRangedInt(in, "Enter year", 1921, 2020);
        int month = SafeInput.getRangedInt(in, "Enter month", 1, 12);

        int maxDay;

        switch(month)
        {
            case 2:
                maxDay = 29;
                break;
            case 4: case 6: case 9: case 11:
            maxDay = 30;
            break;
            default:
                maxDay = 31;
        }

        int day = SafeInput.getRangedInt(in, "Enter day", 1, maxDay);
        int hour = SafeInput.getRangedInt(in, "Enter hour", 1, 24);
        int minute = SafeInput.getRangedInt(in, "Enter minute", 1, 59);

        System.out.println("\nDOB: " + month + "/" + day + "/" + year +
                " " + hour + ":" + minute);
    }
}