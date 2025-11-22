package model;
import java.util.Objects;
public class Customer {
    private String firstName, lastName, email;
    public Customer(String first, String last, String email){
        if (!email.matches("^(.+)@(.+).com$")) throw new IllegalArgumentException();
        this.firstName=first;this.lastName=last;this.email=email;
    }
    public String getEmail(){ return email; }
    public String toString(){ return firstName + " " + lastName + " " + email; }
    public boolean equals(Object o){ return o instanceof Customer && ((Customer)o).email.equals(email);}
    public int hashCode(){ return Objects.hash(email); }
}
