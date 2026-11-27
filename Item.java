package ProjectsClasses;

public class Item {
    private String name;    private double price;    private int quantity;
    public Item(String name, double price, int quantity) {
        this.name=name;
    this.price=price;
    this.quantity=quantity;}

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public void reduceQuantity() {
        this.quantity -= 1;
    }
    public String toString(){
    	return name + "  x" + quantity + "  DA" + String.format("%.2f", price * quantity);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Item)) return false;
        Item other = (Item) o;
        return this.name.equals(other.name) && this.price == other.price;
    }
}
