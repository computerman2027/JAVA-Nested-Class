package localInnerClass;

public class HotelMain {

    public static void main(String[] args) {
        Hotel hotel = new Hotel("sunshine hotel",15,7);
        hotel.reserveRoom("tom",5);
        hotel.reserveRoom("tom2",5);
        hotel.reserveRoom("",1);
        hotel.reserveRoom("jerry",1);
    }
}
