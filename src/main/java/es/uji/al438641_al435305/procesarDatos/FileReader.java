package es.uji.al438641_al435305.procesarDatos;

import es.uji.al438641_al435305.caracteristicas.Table;
import java.io.File;
import java.io.FileNotFoundException;
import java.net.URISyntaxException;
import java.util.Scanner;

public abstract class FileReader<T extends Table> extends ReaderTemplate<T> { // TODO preguntar por que esta clase se tiene que declarar como abstracta
    protected Scanner scanner;

    public FileReader(T table, String sourceName) {
        super(table, sourceName);
    }

    @Override
    void openSource(String source) {
        try {
            String sourceRoute = getClass().getClassLoader().getResource(source).toURI().getPath();
            this.scanner = new Scanner(new File(sourceRoute));
        } catch (URISyntaxException e) {
            throw new RuntimeException("Error al abrir la fuente de datos: " + source, e);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    void closeSource() {
        if (this.scanner != null)
            this.scanner.close();
    }

    @Override
    boolean hasMoreData() {
        return this.scanner.hasNextLine();
    }

    @Override
    String getNextData() {
        return this.scanner.nextLine();
    }
}
