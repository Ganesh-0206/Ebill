package bill;

public class Bill {

    int[] purchasedItemIds;
    int[] quantities;
    Item[] storeItems;

    public Bill(int[] purchasedItemIds, int[] quantities, Item[] storeItems) {
        this.purchasedItemIds = purchasedItemIds;
        this.quantities = quantities;
        this.storeItems = storeItems;
    }

    public double calculateTotal() {
        double total = 0;

        for (int i = 0; i < purchasedItemIds.length; i++) {
            int id = purchasedItemIds[i];
            int qty = quantities[i];

            for (Item item : storeItems) {
                if (item.getId() == id) {
                    total += item.getUnitPrice() * qty;
                }
            }
        }

        return total;
    }
}
