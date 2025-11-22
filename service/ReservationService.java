package service;
import model.*;
import java.util.*;
public class ReservationService {
    private static ReservationService instance=null;
    private Map<String, IRoom> rooms=new HashMap<>();
    private List<Reservation> reservations=new ArrayList<>();
    public static ReservationService getInstance(){ if(instance==null)instance=new ReservationService(); return instance; }
    public void addRoom(IRoom room){ rooms.put(room.getRoomNumber(), room); }
    public IRoom getARoom(String id){ return rooms.get(id); }
    public Collection<IRoom> getAllRooms(){ return rooms.values(); }
    public Reservation reserveRoom(Customer c, IRoom r, Date i, Date o){ Reservation res=new Reservation(c,r,i,o); reservations.add(res); return res; }
    public Collection<Reservation> getCustomerReservations(String email){
        List<Reservation> list=new ArrayList<>();
        for(Reservation r: reservations) if(r.getCustomer().getEmail().equals(email)) list.add(r);
        return list;
    }
    private boolean overlap(Date a1,Date a2,Date b1,Date b2){ return a1.before(b2) && a2.after(b1); }
    public Collection<IRoom> findRooms(Date in, Date out){
        List<IRoom> avail=new ArrayList<>(rooms.values());
        for(Reservation r: reservations) if(overlap(in,out,r.getCheckInDate(),r.getCheckOutDate())) avail.remove(r.getRoom());
        return avail;
    }
}
