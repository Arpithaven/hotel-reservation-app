package api;
import model.*;
import service.*;
import java.util.*;
public class HotelResource {
    private static HotelResource instance=null;
    private CustomerService cs=CustomerService.getInstance();
    private ReservationService rs=ReservationService.getInstance();
    public static HotelResource getInstance(){ if(instance==null)instance=new HotelResource(); return instance; }
    public Customer getCustomer(String email){ return cs.getCustomer(email); }
    public void createACustomer(String email,String f,String l){ cs.addCustomer(email,f,l); }
    public IRoom getRoom(String r){ return rs.getARoom(r); }
    public Reservation bookRoom(String email, IRoom room, Date in, Date out){ return rs.reserveRoom(cs.getCustomer(email),room,in,out); }
    public Collection<Reservation> getCustomerReservations(String email){ return rs.getCustomerReservations(email); }
    public Collection<IRoom> findRooms(Date in,Date out){ return rs.findRooms(in,out); }
}
