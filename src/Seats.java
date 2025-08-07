import java.util.Arrays;
public class Seats {

    boolean [][]Seats_map = new boolean[7][];
    private int Economy_window;
    private int Economy_aisle;
    private int Economy_exit;
    private int Business_window;
    private int Business_aisle;
    private int First_Class_window;
    private int First_Class_aisle;
    Seats(int Economy_window, int Economy_aisle, int Economy_exit,
          int Business_window, int Business_aisle,
          int First_Class_window, int First_Class_aisle)
    {
        Seats_map[0] = new boolean[Economy_window];
        Seats_map[1] = new boolean[Economy_aisle];
        Seats_map[2] = new boolean[Economy_exit];
        Seats_map[3] = new boolean[Business_window];
        Seats_map[4] = new boolean[Business_aisle];
        Seats_map[5] = new boolean[First_Class_window];
        Seats_map[6] = new boolean[First_Class_aisle];

        this.Economy_window = Economy_window;
        this.Economy_aisle = Economy_aisle;
        this.Economy_exit = Economy_exit;
        this.Business_window = Business_window;
        this.Business_aisle = Business_aisle;
        this.First_Class_window = First_Class_window;
        this.First_Class_aisle = First_Class_aisle;

        for (boolean []row : Seats_map)
        {
            Arrays.fill (row, false);
        }
    }

    Seats(Seats copied)
    {
        Seats_map[0] = new boolean[copied.Economy_window];
        Seats_map[1] = new boolean[copied.Economy_aisle];
        Seats_map[2] = new boolean[copied.Economy_exit];
        Seats_map[3] = new boolean[copied.Business_window];
        Seats_map[4] = new boolean[copied.Business_aisle];
        Seats_map[5] = new boolean[copied.First_Class_window];
        Seats_map[6] = new boolean[copied.First_Class_aisle];

        this.Economy_window = copied.Economy_window;
        this.Economy_aisle = copied.Economy_aisle;
        this.Economy_exit = copied.Economy_exit;
        this.Business_window = copied.Business_window;
        this.Business_aisle = copied.Business_aisle;
        this.First_Class_window = copied.First_Class_window;
        this.First_Class_aisle = copied.First_Class_aisle;
    }

    boolean Seat_exist(Seat_Classes Class, Availability_status status)
    {
        if(Class != Seat_Classes.economy && status == Availability_status.exit)
        {
            System.out.println("\nThe chosen class doesn't have this section of seats.");
            return false;
        }

        if(Class == Seat_Classes.economy)
        {
            if(status == Availability_status.window)
            {
                if (Economy_window > 0)
                    return true;
                else
                    return false;
            }
            else if(status == Availability_status.aisle)
            {
                if (Economy_aisle > 0)
                    return true;
                else
                    return false;
            }
            else //if(status == Availability_status.exit)
            {
                if (Economy_exit > 0)
                    return true;
                else
                    return false;
            }
        }
        else if(Class == Seat_Classes.business)
        {
            if(status == Availability_status.window)
            {
                if (Business_window > 0)
                    return true;
                else
                    return false;
            }
            else //if(status == Availability_status.aisle)
            {
                if (Business_aisle > 0)
                    return true;
                else
                    return false;
            }
        }
        else //if(Class == Seat_Classes.first_class)
        {
            if(status == Availability_status.window)
            {
                if (First_Class_window > 0)
                    return true;
                else
                    return false;
            }
            else //if(status == Availability_status.aisle)
            {
                if (First_Class_aisle > 0)
                    return true;
                else
                    return false;
            }
        }
    }

    boolean book_Seat(Seat_Classes Class, Availability_status status)
    {
        if(Class != Seat_Classes.economy && status == Availability_status.exit)
        {
            System.out.println("\nThe chosen class doesn't have this section of seats.");
            return false;
        }

        int row = -1;
        if(Class == Seat_Classes.economy)
        {
            if(status == Availability_status.window)
            {
                if (Economy_window > 0)
                {
                    row = 0;
                    Economy_window--;
                }
            }
            else if(status == Availability_status.aisle)
            {
                if (Economy_aisle > 0)
                {
                    row = 1;
                    Economy_aisle--;
                }
            }
            else //if(status == Availability_status.exit)
            {
                if (Economy_exit > 0)
                {
                    row = 2;
                    Economy_exit--;
                }
            }
        }
        else if(Class == Seat_Classes.business)
        {
            if(status == Availability_status.window)
            {
                if (Business_window > 0)
                {
                    row = 3;
                    Business_window--;
                }
            }
            else //if(status == Availability_status.aisle)
            {
                if (Business_aisle > 0)
                {
                    row = 4;
                    Business_aisle--;
                }
            }
        }
        else //if(Class == Seat_Classes.first_class)
        {
            if(status == Availability_status.window)
            {
                if (First_Class_window > 0)
                {
                    row = 5;
                    First_Class_window--;
                }
            }
            else //if(status == Availability_status.aisle)
            {
                if (First_Class_aisle > 0)
                {
                    row = 6;
                    First_Class_aisle--;
                }
            }
        }
        if(row < 0)
            return false;

        for(int i = 0; i < Seats_map[row].length; i++)
            if(Seats_map[row][i] == false)
            {
                Seats_map[row][i] = true;
                break;
            }
        return true;
    }
    int get_available_seats()
    {
        return Economy_window +
                Economy_aisle +
                Economy_exit +
                Business_window +
                Business_aisle +
                First_Class_window +
                First_Class_aisle;
    }
    public static enum Seat_Classes
    {
        economy,
        business,
        first_class;
    }

    public static enum Availability_status {
        window,
        aisle,
        exit ;
    }
}