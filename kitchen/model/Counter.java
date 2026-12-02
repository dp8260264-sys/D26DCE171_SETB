package kitchen.model;
public class Counter implements Runnable {
    private String name;
    private String[] items;
    private DaySales sales;
    private int bills = 0;
    private int rejected = 0;
    private int amount=0;
    public Counter (String name,String[] items , DaySales sales) {
        this.name= name;
        this.items= items;
        this .sales= sales;
    }
}
public String getName() {
    return name;
} 
public int getBills() {
    return bills;
}
public int getRejected() {
    return rejected;
}
public int getAmount() {
    return amount;
}