package main;


import java.io.*;
import java.util.ArrayList;

public class CustomerStore {

    private static final String FILE_NAME = "customers.dat";

    public static ArrayList<Customer> customers = loadCustomers();

    // Add new customer
    public static boolean addCustomer(Customer customer) {

        for (Customer c : customers) {

            if (c.getUsername().equalsIgnoreCase(customer.getUsername())
                    || c.getAccountNumber().equals(customer.getAccountNumber())) {

                return false;
            }
        }

        customers.add(customer);
        saveCustomers();

        return true;
    }

    // Login customer
    public static Customer login(String username, String password) {

        for (Customer c : customers) {

            if (c.getUsername().equalsIgnoreCase(username)
                    && c.checkPassword(password)) {

                return c;
            }
        }

        return null;
    }

    // Save customer data
    public static void saveCustomers() {

        try (ObjectOutputStream output =
                new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            output.writeObject(customers);

        } catch (IOException e) {

            System.out.println("Error saving customer data: " + e.getMessage());
        }
    }

    // Load customer data
    @SuppressWarnings("unchecked")
    private static ArrayList<Customer> loadCustomers() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input =
                new ObjectInputStream(new FileInputStream(file))) {

            return (ArrayList<Customer>) input.readObject();

        } catch (IOException | ClassNotFoundException e) {

            System.out.println("Error loading customer data: " + e.getMessage());

            return new ArrayList<>();
        }
    }
}
