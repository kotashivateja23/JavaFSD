import java.util.*;

class Order{
protected String orderID;
protected double totalAmount;
protected String orderDate;
//Parent constructor
public Order(String orderId, double totalAmount){
this.orderID = orderId;
this.totalAmount = totalAmount;
this.orderDate = new Date().toString();
System.out.println("order created:"+orderId);
}
//Parent method
public double calculateDiscount(){
return totalAmount * 0.05;
}

public void displayOrder(){
System.out.println("Order ID: "+orderID);
System.out.println("Total Amount: ₹"+totalAmount);
System.out.println("Order Date: "+orderDate);
}
}

class PremiumOrder extends Order{
private String membershipTier;
private double cashback;

public PremiumOrder(String orderId, double totalAmount, String membershipTier){
super(orderId,totalAmount);
this.membershipTier = membershipTier;
this.cashback = totalAmount * 0.10;
System.out.println("Cashback: ₹"+cashback);
System.out.println("Premium order with "+membershipTier+" membership");

}                                       

@Override
public double calculateDiscount(){
double baseDiscount = super.calculateDiscount();
double premiumDiscount = totalAmount * 0.10;
double finalDiscount = baseDiscount + premiumDiscount;
System.out.println("Premium discount applied: ₹"+finalDiscount);
return finalDiscount;
}

@Override
public void displayOrder(){
super.displayOrder();
System.out.println("Membership: "+membershipTier);
System.out.println("Cashback: ₹"+cashback);
}
}

public class EcommerceApp{

public static void main(String[] args){
PremiumOrder order = new PremiumOrder("ORD123", 5000, "Gold");
order.displayOrder();
order.calculateDiscount();
}
}
