public class CityHousing {

    private HousingSociety[] societies;
    private int size;

    public CityHousing() {
        societies = new HousingSociety[2];
        societies[0] = new HousingSociety("LDA Avenue 1");
        societies[1] = new HousingSociety("LDA Avenue 2");
        size = 2;
    }

    public HousingSociety findSociety(String name) {
        for (int i = 0; i < size; i++) {
            if (societies[i].getName().equals(name)) {
                return societies[i];
            }
        }
        return null;
    }
}
