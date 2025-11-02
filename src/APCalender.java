public class APCalender
{
    private static boolean isLeapYear(int year)
    {
        if (year % 400 == 0)
        {
            return true;
        }
        else if (year % 100 == 0)
        {
            return false;
        }
        else
        {
            return year % 4 == 0;
        }
    }

    public static int numberOfLeapYears(int year1, int year2)
    {
        int count = 0;
        for (int year = year1; year <= year2; year++)
        {
            if (isLeapYear(year))
            {
                count++;
            }
        }
        return count;
    }

    private static int firstDayOfYear(int year)
    {
        int day = 6; // January 1, 2000 was a Saturday
        for (int y = 2000; y < year; y++)
        {
            if (isLeapYear(y))
            {
                day = (day + 2) % 7;
            }
            else
            {
                day = (day + 1) % 7;
            }
        }
        return day;
    }

    private static int dayOfYear(int month, int day, int year)
    {
        int dayNum = day;
        for (int m = 1; m < month; m++)
        {
            if (m == 1 || m == 3 || m == 5 || m == 7 || m == 8 || m == 10 || m == 12)
            {
                dayNum += 31;
            }
            else if (m == 4 || m == 6 || m == 9 || m == 11)
            {
                dayNum += 30;
            }
            else if (m == 2)
            {
                if (isLeapYear(year))
                {
                    dayNum += 29;
                }
                else
                {
                    dayNum += 28;
                }
            }
        }
        return dayNum;
    }

    public static int dayOfWeek(int month, int day, int year)
    {
        int firstDay = firstDayOfYear(year);
        int dayNum = dayOfYear(month, day, year);
        int weekDay = (firstDay + dayNum - 1) % 7;
        return weekDay;
    }
}