package fonction;

public class Grid<T> {

    private final Object[][] array;
    private final int rows;
    private final int cols;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.array = new Object[rows][cols];
    }

    public void set(int row, int col, T value) {
        array[row][col] = value;
    }

    @SuppressWarnings("unchecked")
    public T get(int row, int col) {
        return (T) array[row][col];
    }

    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    
}