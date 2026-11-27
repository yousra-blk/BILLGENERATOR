package ProjectsClasses;

import java.util.ArrayList;
import java.util.List;

public class ReceiptBuilder {
    private List<Item> items = new ArrayList<>();
    public void addItem(Item item) {items.add(item);  }



    public String buildReceipt(int receiptId, String cashierName) {
        StringBuilder sb = new StringBuilder();

        sb.append("===========================\n");
        sb.append("       BILL RECEIPT        \n");
        sb.append("===========================\n");
        sb.append(String.format("Receipt #: %d\n", receiptId));
        sb.append("---------------------------\n");
        sb.append(String.format("%-15s %-5s %s\n", "Item", "Qty", "Price"));
        sb.append("---------------------------\n");

        double total = 0;

        for (Item item : items) {
            double lineTotal = item.getPrice() * item.getQuantity();
            total += lineTotal;
            sb.append(String.format("%-15s x%-3d %.2f DA\n",
                item.getName(),
                item.getQuantity(),
                lineTotal));
        }

        sb.append("---------------------------\n");
        sb.append(String.format("TOTAL:         %.2f DA\n", total));
        sb.append("===========================\n");
        sb.append("      Thank you!           \n");
        sb.append("  Please come again!       \n");
        sb.append("===========================\n");
        sb.append(String.format("Served by: %s\n", cashierName));
        sb.append("===========================\n");

        return sb.toString();
    }



        public void clear() { items.clear(); }

    public void removeItem(Item item) {
        items.remove(item);
    }
    public double getTotal() {

        double total = 0;

        // loop through all items
        for (Item item : items) {

            total += item.getPrice() * item.getQuantity();
        }
        return total;}


        public List<Item> getItems() { return items; }


  
}

