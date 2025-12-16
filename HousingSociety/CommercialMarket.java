public class CommercialMarket {
    private String name;
    private Shop[] shops;
    private int size;

    public CommercialMarket(String name, int count) {
        this.name = name;
        shops = new Shop[count];
        size = count;
        for (int i = 0; i < count; i++) {
            shops[i] = new Shop("S-" + (i + 1));
        }
    }

    public Shop[] firstVacantShops(int n) {
        int count = 0;
        for (Shop s : shops)
            if (s.isAvailable()) count++;

        int limit = Math.min(n, count);
        Shop[] result = new Shop[limit];

        int idx = 0;
        for (Shop s : shops) {
            if (s.isAvailable() && idx < limit)
                result[idx++] = s;
        }
        return result;
    }

    @Override
    public String toString() {
        return "Market: " + name + " | Shops: " + size;
    }
}
