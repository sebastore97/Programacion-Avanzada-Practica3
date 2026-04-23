package es.uji.al438641_al435305.procesar_datos;

import es.uji.al438641_al435305.caracteristicas.Row;
import es.uji.al438641_al435305.caracteristicas.Table;
import java.util.ArrayList;
import java.util.List;

public class CSVUnlabeledFileReader extends FileReader<Table> {
    public CSVUnlabeledFileReader(String sourceName) {
        super(new Table(), sourceName);
    }

    @Override
    void processHeaders(String headers) {
        List<String> elementsHeaders = new ArrayList<>(List.of(headers.split(",")));
        this.table.setHeaders(elementsHeaders); // Se puede utilizar table, ya que se hereda de FileReader que a su vez es herdedado de ReaderTemplate, y porque tiene el modificador de acceso protected
    }

    @Override
    void processData(String data) {
        List<String> elementsData = new ArrayList<>(List.of(data.split(",")));
        List<Double> elementsDataDoubleType = new ArrayList<>();

        for (String element : elementsData)
            elementsDataDoubleType.add(Double.parseDouble(element));

        this.table.addRow(new Row(elementsDataDoubleType));
    }

}
