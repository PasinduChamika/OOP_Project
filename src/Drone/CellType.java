
public enum CellType {
    S3(3),  // 3 cells → 11.1V
    S4(4),  // 4 cells → 14.8V
    S5(5),  // 5 cells → 18.5V
    S6(6);  // 6 cells → 22.2V

    private final int cellCount;

    CellType(int count) {
        this.cellCount = count;
    }

    public int getCellCount() {
        return cellCount;
    }

    public double getNominalVoltage() {
        return cellCount * 3.7;
    }
}