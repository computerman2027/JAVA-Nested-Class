package localInnerClass;

public class Hotel {

    private String name;
    private int totalRooms;
    private int reservedRooms;

    public Hotel(String name, int totalRooms, int reservedRooms) {
        this.name = name;
        this.totalRooms = totalRooms;
        this.reservedRooms = reservedRooms;
    }

    public void reserveRoom(String guestname, int numOfRooms)
    {
        class ReservationValidator
        {
            {
                System.out.println("ReservationValidator Object is created");
            }
            boolean validate()
            {
                if(guestname==null || guestname.isBlank())
                {
                    System.out.println("Guest name not empty ");
                    return false;
                }
                if(numOfRooms<0)
                {
                    System.out.println("number of rooms should be positive");
                    return false;
                }
                if(reservedRooms + numOfRooms > totalRooms)
                {
                    System.out.println("Not enough rooms available");
                    return false;
                }
                return true;
            }
        }

        ReservationValidator validator = new ReservationValidator();

        if(validator.validate())
        {
            reservedRooms+=numOfRooms;

            System.out.println("Reservation confirmed for " + guestname + " of "+ numOfRooms);
        }
        else
        {
            System.out.println("Reservation failed ");
        }

    }
}
