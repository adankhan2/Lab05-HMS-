public class Plot {
    protected String id;
    protected PlotType type;
    protected ShapeType shape;
    protected double[] dims;   // dimensions depend on shape
    protected double area;
    protected double price;
    protected boolean available;

    public Plot(String id, PlotType type, ShapeType shape, double[] dims) {
        this.id = id;
        this.type = type;
        this.shape = shape;
        this.dims = dims;
        this.available = true;
        this.area = computeArea();
        this.price = computeBasePrice();
    }

    protected double computeArea() {
        switch (shape) {
            case RECTANGLE:
                return dims[0] * dims[1]; // width * depth
            case TRAPEZOID:
                return ((dims[0] + dims[1]) / 2.0) * dims[2]; // front+back /2 * depth
            case L_SHAPE:
                return (dims[0] * dims[1]) + (dims[2] * dims[3]);
            default:
                return 0;
        }
    }

    protected double computeBasePrice() {
        switch (type) {
            case RES_5_MARLA: return 4_000_000;
            case RES_10_MARLA: return 7_500_000;
            case RES_1_KANAL: return 14_000_000;
            case COMM_SHOP: return 3_000_000;
            case COMM_OFFICE: return 5_000_000;
            case PARKING: return 200_000;
            default: return 0;
        }
    }

    public boolean book() {
        if (!available) return false;
        available = false;
        return true;
    }

    public boolean cancel() {
        if (available) return false;
        available = true;
        return true;
    }

    public boolean isAvailable() {
        return available;
    }

    public PlotType getType() {
        return type;
    }

    public double getArea() {
        return area;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return id + " | " + type +
                " | Area: " + area +
                " su | Price: " + price +
                " PKR | " + (available ? "AVAILABLE" : "BOOKED");
    }
}
