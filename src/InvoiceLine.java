public class InvoiceLine {
    private int productNumber;
    private String name;
    private int amount;
    private double price;

    public InvoiceLine(int productNumber, String name, int amount, double price){
        this.productNumber = productNumber;
        this.name = name;
        this.amount = amount;
        this.price = price;
    }

    public int getProductNumber(){
        return this.productNumber;
    }

    public String getName(){
        return this.name;
    }

    public int getAmount(){
        return this.amount;
    }

    public double getPrice(){
        return this.price;
    }

   @Override
   public String toString(){
        return String.format("""
                %-20d%-20s%-20d%.0f
                """, productNumber, name, amount, price);
   }
}
