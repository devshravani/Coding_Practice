using System;
class WeekDays
{
    string[] days =
    {
        "Monday",
        "Tuesday",
        "Wednesday",
        "Thursday",
        "Friday",
        "Saturday",
        "Sunday"
    };

    //declare an indexer
    public string this[int index]
    {
        get
        {
            return days[index];
        }
    }
}
class Program
{
    static void Main()
    {
        WeekDays obj = new WeekDays();

        Console.WriteLine("Days of the week");

        for (int i = 0; i<7; i++)
        {
            Console.WriteLine("Day "+i+ " : " +obj[i]);
        }
    }
}