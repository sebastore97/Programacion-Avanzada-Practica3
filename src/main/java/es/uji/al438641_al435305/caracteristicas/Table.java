package es.uji.al438641_al435305.caracteristicas;

import java.util.List;
import java.util.ArrayList;

public class Table {
    private List<String> headers;
    private List<Row> rows;

    public Table() {
        this.headers = new ArrayList<>();
        this.rows = new ArrayList<>();
    }

    public void setHeaders(List<String> headers) {
        this.headers = headers;
    }

    public List<String> getHeaders() {
        return this.headers;
    }

    public void addRow(Row row) {
        this.rows.add(row);
    }

    public int getRowCount() {
        return this.rows.size();
    }

    public Row getRowAt(int numRow) {
        return this.rows.get(numRow);
    }

    public List<Double> getColumnAt(int numColumn) {
        if (numColumn < 0 || numColumn > this.rows.size())
            throw new IndexOutOfBoundsException();

        List<Double> column = new ArrayList<>();

        for (Row row : this.rows)
            column.add(row.getData().get(numColumn));

        return column;
    }
}
