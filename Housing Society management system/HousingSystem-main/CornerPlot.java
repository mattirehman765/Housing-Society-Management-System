public class CornerPlot extends Plot {
    private int w1;
    private int w2;
    private final int premiumPercent = 8;
    private double finalPrice;

    // For Rectangles
    CornerPlot(int width, int height, int w1, int w2, int rows, int cols, PlotType plottype, ShapeType shapetype, boolean isAvailable) {
        super(width, height, rows, cols, plottype, shapetype, isAvailable);
        this.w1 = w1;
        this.w2 = w2;
        applyCornerPremium();
    }

    // For Trapezoid
    CornerPlot(int front, int back, int depth, int rows, int cols, PlotType plottype, ShapeType shapetype, boolean isAvailable) {
        super(front, back, depth, rows, cols, plottype, shapetype, isAvailable);
        this.w1 = -1;
        this.w2 = -1;
        applyCornerPremium();
    }

    private void applyCornerPremium() {
        double basePrice = plottype.getPrice();
        finalPrice = basePrice + (basePrice * premiumPercent / 100.0);
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    @Override
    public String toString() {
        if (w1 == -1 && w2 == -1)
            return String.format("%s (CornerPlot: Trapezoid +%d%% premium, Final Price=%.2f)", super.toString(), premiumPercent, finalPrice);
        else
            return String.format("%s (CornerPlot: w1=%d, w2=%d, +%d%% premium, Final Price=%.2f)", super.toString(), w1, w2, premiumPercent, finalPrice);
    }
}
