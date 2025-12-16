public class CornerPlot extends Plot {
    private double secondFrontWidth;

    public CornerPlot(String id, PlotType type, ShapeType shape,
                      double[] dims, double secondFrontWidth) {
        super(id, type, shape, dims);
        this.secondFrontWidth = secondFrontWidth;
        this.price = this.price * 1.08; // 8% premium
    }

    @Override
    public String toString() {
        return super.toString() + " (CORNER)";
    }
}
