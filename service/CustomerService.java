package service;
import model.Customer;
import java.util.*;
public class CustomerService {
    private static CustomerService instance=null;
    private Map<String, Customer> customers=new HashMap<>();
    public static CustomerService getInstance(){ if(instance==null)instance=new CustomerService(); return instance; }
    public void addCustomer(String email,String first,String last){ customers.put(email,new Customer(first,last,email)); }
    public Customer getCustomer(String email){ return customers.get(email); }
    public Map<String,Customer> getAllCustomers(){ return customers; }
}
