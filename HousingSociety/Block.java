public class Block {

    private String name;
    private Plot[][] plots;
    private Park[] parks;
    private CommercialMarket market;

    public Block(String name) {
        this.name = name;
        preloadPlots();

        parks = new Park[] {
            new Park("Central Park", ShapeType.RECTANGLE, new double[]{40, 30})
        };

        market = new CommercialMarket("Main Market", 15);
    }

    public String getName() {
        return name;
    }

    private void preloadPlots() {
        int[] lengths = {10, 11, 12, 13, 14};
        plots = new Plot[5][];

        for (int i = 0; i < 5; i++) {
            plots[i] = new Plot[lengths[i]];

            for (int j = 0; j < lengths[i]; j++) {

                int street = i + 1;
                String id = street + "-" + String.format("%03d", j + 1);

                PlotType type;
                ShapeType shape = ShapeType.RECTANGLE;
                double[] dims = {10, 20};

                switch (street) {
                    case 1 -> type = PlotType.RES_5_MARLA;
                    case 2 -> type = PlotType.RES_10_MARLA;
                    case 3 -> {
                        type = PlotType.RES_1_KANAL;
                        shape = ShapeType.TRAPEZOID;
                        dims = new double[]{30, 25, 40};
                    }
                    case 4 -> type = PlotType.COMM_SHOP;
                    default -> type = PlotType.COMM_OFFICE;
                }

                if ((j + 1) % 5 == 0) {
                    type = PlotType.PARKING;
                }

                if (street <= 3 && (j + 1) % 4 == 0) {
                    plots[i][j] = new CornerPlot(id, type, shape, dims, 12);
                } else {
                    plots[i][j] = new Plot(id, type, shape, dims);
                }
            }
        }
    }

    public Plot findPlot(String plotId) {
        for (Plot[] row : plots) {
            for (Plot p : row) {
                if (p.getId().equals(plotId)) {
                    return p;
                }
            }
        }
        return null;
    }

    public void printLayout() {
        System.out.println("Block " + name);
        for (Plot[] row : plots) {
            for (Plot p : row) {
                System.out.print(p.isAvailable() ? "A " : "X ");
            }
            System.out.println();
        }
    }

    public CommercialMarket getMarket() {
        return market;
    }
}
