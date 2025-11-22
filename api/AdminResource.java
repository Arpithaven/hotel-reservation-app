package api;
import model.*;
import service.*;
import java.util.*;
public class AdminResource {
    private static AdminResource instance=null;
    private CustomerService cs=CustomerService.getInstance();
    private ReservationService rs=ReservationService.getInstance();
    public static AdminResource getInstance(){ if(instance==null)instance=new AdminResource(); return instance;}
    public Map<String,Customer> getAllCustomers(){ return cs.getAllCustomers(); }
    public Collection<IRoom> getAllRooms(){ return rs.getAllRooms(); }
    public void addRoom(IRoom room){ rs.addRoom(room); }
}
