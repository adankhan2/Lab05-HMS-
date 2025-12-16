public class Park {
    private String name;
    private ShapeType shape;
    private double[] dims;
    private double area;

    public Park(String name, ShapeType shape, double[] dims) {
        this.name = name;
        this.shape = shape;
        this.dims = dims;
        this.area = computeArea();
    }

    private double computeArea() {
        return dims[0] * dims[1];
    }

    @Override
    public String toString() {
        return "Park: " + name + " | Area: " + area + " su";
    }
}
