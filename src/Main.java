public class Main
{
    public static void main(String[] args)
    {
        System.out.println("Leap years from 2000 to 2020: " + APCalender.numberOfLeapYears(2000, 2020));
        System.out.println("January 5, 2019: " + APCalender.dayOfWeek(1, 5, 2019));
        System.out.println("January 10, 2019: " + APCalender.dayOfWeek(1, 10, 2019));
        System.out.println("January 1, 2000: " + APCalender.dayOfWeek(1, 1, 2000));
    }
}
