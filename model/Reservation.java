package model;
import java.util.Date;
public class Reservation {
    private Customer customer; private IRoom room; private Date in; private Date out;
    public Reservation(Customer c, IRoom r, Date i, Date o){customer=c;room=r;in=i;out=o;}
    public Customer getCustomer(){return customer;}
    public IRoom getRoom(){return room;}
    public Date getCheckInDate(){return in;}
    public Date getCheckOutDate(){return out;}
    public String toString(){ return customer + " " + room; }
}
