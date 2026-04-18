package es.uji.al438641_al435305.procesarDatos;

import es.uji.al438641_al435305.caracteristicas.Row;
import es.uji.al438641_al435305.caracteristicas.RowWithLabel;
import es.uji.al438641_al435305.caracteristicas.Table;
import es.uji.al438641_al435305.caracteristicas.TableWithLabels;
import java.io.*;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CSV {
    public Table readTable(String nombreFichero) throws IOException, URISyntaxException {
        String rutaFichero = getClass().getClassLoader().getResource(nombreFichero).toURI().getPath();
        File fichero = new File(rutaFichero);

        try (Scanner sc = new Scanner(fichero)) {
            String header = sc.nextLine();
            String[] headerElements = header.split(",");
            List<String> attributes = new ArrayList<>();

            for (String attribute : headerElements)
                attributes.add(attribute);

            Table table = new Table();
            table.setHeaders(attributes);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] lineElements = line.split(",");
                List<Double> sample = new ArrayList<>();

                for (String element : lineElements)
                    sample.add(Double.parseDouble(element));

                table.addRow(new Row(sample));
            }

            return table;
        }
    }

    public TableWithLabels readTableWithLabels(String nombreFichero) throws IOException, URISyntaxException {
        String rutaFichero = getClass().getClassLoader().getResource(nombreFichero).toURI().getPath();
        File fichero = new File(rutaFichero);

        try (Scanner sc = new Scanner(fichero)) {
            String header = sc.nextLine();
            String[] headerElements = header.split(",");
            List<String> attributes = new ArrayList<>();

            for (int i = 0; i < headerElements.length - 1; i++)
                attributes.add(headerElements[i]);

            TableWithLabels tableWithLabels = new TableWithLabels();
            tableWithLabels.setHeaders(attributes);

            String lastHeader = headerElements[headerElements.length - 1];
            tableWithLabels.setLabelClass(lastHeader);

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] lineElements = line.split(",");
                List<Double> sample = new ArrayList<>();

                for (int i = 0; i < lineElements.length -1 ; i++)
                    sample.add(Double.parseDouble(lineElements[i]));

                String label = lineElements[lineElements.length - 1];
                tableWithLabels.addRow(new RowWithLabel(sample, label));
            }

            return tableWithLabels;
        }
    }
}
