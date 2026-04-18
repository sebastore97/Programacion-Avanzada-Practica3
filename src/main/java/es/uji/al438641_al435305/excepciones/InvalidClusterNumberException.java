package es.uji.al438641_al435305.excepciones;

public class InvalidClusterNumberException extends RuntimeException {
    private int invalidClusters;
    private int totalData;

    public InvalidClusterNumberException(int invalidClusters, int totalData) {
        super("Número de clústeres inválido: " + invalidClusters + ". No puede ser mayor que el total de datos" + totalData);
        this.invalidClusters = invalidClusters;
        this.totalData = totalData;
    }

    public int getNumberOfClusters() {
        return this.invalidClusters;
    }

    public int getTotalData() {
        return this.totalData;
    }
}
