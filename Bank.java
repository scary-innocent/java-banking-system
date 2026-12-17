import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Bank {
    private ArrayList<Customer> customers = new ArrayList<>();
    // registering new customers
    public void addCustomer(Customer customer) {
        if(customer != null && !customers.contains(customer)) {
            customers.add(customer);
        }
        
    }
    // retrieving the customer list
    public List<Customer> getCustomers() {
        return Collections.unmodifiableList(customers);
    }
    // finding a customer using their ID
    public Customer findCustomerById(String customerId) {
        for (Customer customer : customers) {
            if (customerId.equals(customer.getCustomerId())) {
                return customer;
            }
        }
        return null;
    }
    public Account findAccountByNumber(String accountNumber) {
        for(Customer customer : customers) {
            for(Account account : customer.getAccounts()) {
                if (accountNumber.equals(account.getAccountNumber())) {
                    return account;
                }
            }
            
        }
        return null;
    }
    // account registration
    public boolean addAccountToCustomer(String customerId, Account account) {
        Customer customer = findCustomerById(customerId);

        if (customer == null || account == null) {
            return false;
        }
        if (findAccountByNumber(account.getAccountNumber()) != null) {
            return false;
}
        customer.addAccount(account);
        return true;
    }
    
    
}
