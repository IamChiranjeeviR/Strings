
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    private static final String BANK_NAME = "SBI";
    private Map<Integer,Customer> customers;

    public Bank(){
        this.customers = new HashMap<>();
    }

    public void addCustomer(int customerId, String customerName){
        if(customers.containsKey(customerId)){
            throw new IllegalArgumentException("Customer Already Exists");
        }
        
        customers.put(
            customerId,
            Customer.createCustomer(customerId, customerName)
        );
    }


    public Customer getCustomer(int customerId){
        return customers.get(customerId);
    }

    public void displayCustomers(){
        for(Customer customer: customers.values()){
            System.out.println(customer);
        }
    }

    public void saveCustomers(){
        try{

            BufferedWriter writer = new BufferedWriter(new FileWriter("data/CustomersData.csv"));

            for(Customer customer: customers.values()){
                writer.write(customer.toString());
                writer.newLine();
            }

            writer.close();

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }

    public void loadCustomers(){
        try{
            BufferedReader reader = new BufferedReader(new FileReader("data/CustomersData.csv"));

            String line;
            while((line = reader.readLine())!= null){
                String[] parts = line.split(",");

                int customerId = Integer.parseInt(parts[0]);
                String customerName = parts[1];

                customers.put(customerId, Customer.createCustomer(customerId, customerName));
            }

        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
    
}
