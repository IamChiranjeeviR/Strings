
class Main{
    public static void main(String[] args) {

        Bank sbi = new Bank();
        // sbi.addCustomer(101, "Chiru");
        // sbi.addCustomer(102, "Shabeera");
        // sbi.addCustomer(103, "Jyothi");
        // sbi.addCustomer(104, "Rasheed");
        // sbi.addCustomer(105, "Bharath");

        // sbi.saveCustomers();

        sbi.loadCustomers();
        sbi.displayCustomers();

        // Customer customer1 = sbi.getCustomer(101);

        // customer1.addAccount(SavingsAccount.createAccount(1001, customer1.getCustomerId(), customer1.getCustomerName(),500));

        // customer1.addAccount(CurrentAccount.createAccount(1002, customer1.getCustomerId(), customer1.getCustomerName(),50000));

        // customer1.saveAccounts();


    }
}