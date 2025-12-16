public class CityDemo {

    public static void main(String[] args) {

        CityHousing lahore = new CityHousing();

        HousingSociety lda1 = lahore.findSociety("LDA Avenue 1");
        Block blockA = lda1.getBlock("A");

        Plot p = blockA.findPlot("3-007");

        System.out.println(p);

        p.book();
        System.out.println("After booking:");
        System.out.println(p);

        p.cancel();
        System.out.println("After cancellation:");
        System.out.println(p);

        blockA.printLayout();

        Shop[] shops = blockA.getMarket().firstVacantShops(3);
        System.out.println("First 3 vacant shops:");
        for (Shop s : shops) {
            System.out.println(s);
        }
    }
}
