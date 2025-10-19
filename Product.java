public class Product {
    private String Id;
    private String Name;
    private double Price;
    private double Discount;
    Product(String Id,String Name,double Price,double Discount){
        this.Id = Id;
        this.Name =Name;
        this.Price = Price;
        this.Discount = Discount;
    }
    public String getId() {
        return Id;
    }
    public String getName() {
        return Name;
    }
    public double getPrice() {
        return Price;
    }
    public double getDiscount() {
        return Discount;
    }
    double priceAfterDiscount (){
        double discount_Amount = (Price * Discount /100);
//        System.out.println("the price amount before discount was " + Price);
//        System.out.println("discounted amount is " + discount_Amount);
//        System.out.println("the price after discount is " + (Price - discount_Amount));
        return Price - discount_Amount;
    }
    double finalPrice(){
        double VAT_percentage = ((double)5/100);
        double priceAfterDiscount = priceAfterDiscount();
        double VAT_amount = priceAfterDiscount * VAT_percentage;
//        System.out.println("the vat amount is " + VAT_amount);
//        System.out.println("the final price with VAT is " + (priceAfterDiscount + VAT_amount));
        return priceAfterDiscount + VAT_amount;
    }
    void display (){
        System.out.println(Name + " original: " + Price + ", after discount: " + priceAfterDiscount()
        + ", final with VAT: " + finalPrice());
    }
}

