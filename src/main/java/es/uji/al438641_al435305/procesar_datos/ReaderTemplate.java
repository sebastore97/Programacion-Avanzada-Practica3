package es.uji.al438641_al435305.procesar_datos;

import es.uji.al438641_al435305.caracteristicas.Table;

abstract class ReaderTemplate<T extends Table> {
    protected T table;
    private String sourceName;
    abstract void openSource(String source);
    abstract void processHeaders(String headers);
    abstract void processData(String data);
    abstract void closeSource();
    abstract boolean hasMoreData(); // Comprueba si hay mas lineas en el fichero.
    abstract String getNextData(); // Obtiene la siguiente linea del fichero.

    public ReaderTemplate(T table, String sourceName) {
        this.table = table;
        this.sourceName = sourceName;
    }

    public T getTable() {
        return this.table;
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public final T readTableFromSource() {
        this.openSource(this.getSourceName());

         if (this.hasMoreData())
             this.processHeaders(this.getNextData());

         while (this.hasMoreData())
             this.processData(this.getNextData());

         this.closeSource();

         return this.getTable();
    }
}
