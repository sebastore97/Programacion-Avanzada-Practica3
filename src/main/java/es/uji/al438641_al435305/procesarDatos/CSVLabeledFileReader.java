package es.uji.al438641_al435305.procesarDatos;

import es.uji.al438641_al435305.caracteristicas.Row;
import es.uji.al438641_al435305.caracteristicas.RowWithLabel;
import es.uji.al438641_al435305.caracteristicas.TableWithLabels;

import java.util.ArrayList;
import java.util.List;

public class CSVLabeledFileReader extends FileReader<TableWithLabels> {
    public CSVLabeledFileReader(String source) {
        super(new TableWithLabels(), source);
    }

    @Override
    void processHeaders(String headers) {
        List<String> elementsHeaders = new ArrayList<>(List.of(headers.split(",")));
        elementsHeaders.removeLast();
        this.table.setHeaders(elementsHeaders);
    }

    @Override
    void processData(String data) {
        List<String> elementsData = new ArrayList<>(List.of(data.split(",")));
        List<Double> elementsDataDoubleType = new ArrayList<>();
        String label = elementsData.removeLast();

        for (String element : elementsData)
            elementsDataDoubleType.add(Double.parseDouble(element));

        this.table.getLabelAsInteger(label);
        this.table.addRow(new RowWithLabel(elementsDataDoubleType, label));
    }
}
