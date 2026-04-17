import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        List<Customer> customers = new ArrayList<>();
        List<InvoiceLine> invoice = new ArrayList<>();

        //Opretter invoice
        invoice.add(new InvoiceLine(0001, "Margherita", 1, 99.00));
        invoice.add(new InvoiceLine(0024, "Spegetti", 2, 120.00));
        invoice.add(new InvoiceLine(0150, "Lasagne", 3, 85.00));

        //Opretter kunder
        customers.add(new Customer("Jens", "11223344", "jens@dk.dk"));
        customers.add(new Customer("Hans", "22334455", "hans@dk.dk"));
        customers.add(new Customer("Bente", "33445566", "bente@dk.dk"));
        customers.add(new Customer("Hanne", "44556677", "hanne@dk.dk"));

        //Opretter/skriver til en kunde CSV fil
        writeCustomersToCSV(customers, "/Users/jeff/Dropbox/Mac (3)/Documents/EK/Programmering" +
                "/Java/1. Semester/pizza-data/src/Customers", "/Customers.csv");

        //Læser og udskriver kunde CSV fil
        System.out.println(readCustomersFromCSV("/Users/jeff/Dropbox/Mac (3)/Documents/EK/Programmering" +
                "/Java/1. Semester/pizza-data/src/Customers/Customers.csv"));

        //Opretter/skriver til en invoice txt fil
        writeInvoiceToTxt(invoice, "/Users/jeff/Dropbox/Mac (3)/Documents/EK/Programmering" +
                "/Java/1. Semester/pizza-data/src/Invoice", "/Invoice.txt");

        System.out.print(readInvoiceLineFromTxt("/Users/jeff/Dropbox/Mac (3)/Documents/EK" +
                "/Programmering/Java/1. Semester" +
                "/pizza-data/src/Invoice/Invoice.txt"));


    }
    public static void writeCustomersToCSV(List<Customer> customers, String filePath, String fileName){
        PrintWriter outputStream = null;

        try{
            outputStream = new PrintWriter(new FileOutputStream((filePath + fileName)));

        }catch(FileNotFoundException e){
            System.out.println("Error opening file");
            System.exit(0);
        }
        System.out.println("Writing to file");

        outputStream.println("NAME;PHONE;EMAIL\n");
        for(Customer customer : customers){
            outputStream.println(customer);
        }
        outputStream.close();

        System.out.println("DONE");


    }

    public static List<Customer> readCustomersFromCSV(String filePath){
        try(Scanner scan = new Scanner(new File(filePath))){

            List<Customer> customers = new ArrayList<>();
            while(scan.hasNext()) {

                String name = scan.nextLine();
                String phone = scan.nextLine();
                String email = scan.nextLine();
                customers.add(new Customer(name, phone, email));
            }

            return customers;

        }catch (FileNotFoundException e) {
            System.out.println("Filen blev ikke fundet");

        }
        return null;
    }

    public static void writeInvoiceToTxt(List<InvoiceLine> invoice, String filePath, String fileName) {
        PrintWriter outputStream = null;

        try {
            outputStream = new PrintWriter(new FileOutputStream((filePath + fileName)));

        } catch (FileNotFoundException e) {
            System.out.println("Error opening file");
            System.exit(0);
        }
        System.out.println("Writing to file");

        for (InvoiceLine line : invoice) {
            outputStream.println(line);
        }

        outputStream.close();

        System.out.println("DONE");
    }

    public static List<InvoiceLine> readInvoiceLineFromTxt(String filePath){
        try(Scanner scan = new Scanner(new File(filePath))){

            List<InvoiceLine> invoice = new ArrayList<>();
            while(scan.hasNextLine()) {

                String line1 = scan.nextLine();
                if (line1.isEmpty()) {
                    return invoice;

                } else {

                    int productNumber = Integer.parseInt(line1.substring(0, 20).trim());
                    String name = line1.substring(20, 40).trim();
                    int amount = Integer.parseInt(line1.substring(40, 60).trim());
                    double price = Double.parseDouble(line1.substring(60).trim());
                    invoice.add(new InvoiceLine(productNumber, name, amount, price));
                }
            }
            return invoice;


        }catch (FileNotFoundException e) {
            System.out.println("Filen blev ikke fundet");

        }
        return null;
    }
}
