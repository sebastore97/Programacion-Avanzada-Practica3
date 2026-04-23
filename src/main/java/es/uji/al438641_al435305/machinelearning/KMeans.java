package es.uji.al438641_al435305.machinelearning;

import es.uji.al438641_al435305.caracteristicas.Table;
import es.uji.al438641_al435305.excepciones.InvalidClusterNumberException;
import java.util.*;

public class KMeans implements Algorithm<Table, List<Double>, Integer> {
    private Table dataTraining;
    private List<List<Double>> centroids = new ArrayList<>(); // Lista de centroides (puntos centrales) de cada cluster que contienen los puntos más próximos a cada centroide
    private int numClusters;
    private int numIterations;
    private Random randomNumberGenerator;
    private Distance distance;

    public KMeans(int numClusters, int numIterations, long seed, Distance distance) {
        this.numClusters = numClusters;
        this.numIterations = numIterations;
        this.distance = distance;
        this.randomNumberGenerator = new Random(seed);
    }

    private Table getDataTraining() {
        return this.dataTraining;
    }

    private List<List<Double>> getCentroids() {
        return this.centroids;
    }

    public int getNumClusters() {
        return this.numClusters;
    }

    public int getNumIterations() {
        return this.numIterations;
    }

    public Distance getDistance() {
        return this.distance;
    }

    @Override
    public void train(Table data) {
        this.validateTrainingData(data);
        this.dataTraining = data;

        // 1. Inicialización
        initializeCentroids();

        List<List<List<Double>>> clusterList = createEmptyClusterList();

        // 2. Bucle principal de entrenamiento
        for (int i = 0; i < this.getNumIterations(); i++) {
            clearClusters(clusterList);
            assignPointsToClusters(clusterList);
            updateCentroids(clusterList);
        }
    }

    private void validateTrainingData(Table data) {
        if (this.getNumClusters() > data.getRowCount())
            throw new InvalidClusterNumberException(this.getNumClusters(), data.getRowCount());
    }

    private void initializeCentroids() {
        Set<Integer> indexCentroids = new HashSet<>();

        while (this.getCentroids().size() < this.getNumClusters()) {
            int index = this.randomNumberGenerator.nextInt(this.getDataTraining().getRowCount());
            if (indexCentroids.add(index))
                this.getCentroids().add(this.getDataTraining().getRowAt(index).getData());
        }
    }

    private void assignPointsToClusters(List<List<List<Double>>> clusterList) {
        for (int x = 0; x < this.getDataTraining().getRowCount(); x++) {
            int id = this.estimate(this.getDataTraining().getRowAt(x).getData());
            clusterList.get(id).add(this.getDataTraining().getRowAt(x).getData());
        }
    }

    private void updateCentroids(List<List<List<Double>>> clusterList) {
        int cols = this.getDataTraining().getRowAt(0).getData().size();

        for (int i = 0; i < this.getNumClusters(); i++) {
            List<Double> newCentroid = this.calculateMean(clusterList.get(i), cols, i);
            this.getCentroids().set(i, newCentroid);
        }
    }

    private List<Double> calculateMean(List<List<Double>> points, int columns, int clusterIndex) {
        if (points.isEmpty())
            return new ArrayList<>(this.getCentroids().get(clusterIndex));

        double[] sum = new double[columns];

        for (List<Double> point : points)
            for (int column = 0; column < columns; column++)
                sum[column] += point.get(column);

        List<Double> mean = new ArrayList<>(columns);

        for (double number : sum)
            mean.add(number / points.size());

        return mean;
    }

    private List<List<List<Double>>> createEmptyClusterList() {
        List<List<List<Double>>> clusterList = new ArrayList<>(this.getNumClusters());

        for (int i = 0; i < this.getNumClusters(); i++)
            clusterList.add(new ArrayList<>());

        return clusterList;
    }

    private void clearClusters(List<List<List<Double>>> clusterList) {
        for (List<List<Double>> cluster : clusterList)
            cluster.clear();
    }

    @Override
    public Integer estimate(List<Double> sample) {
        Distance distance = this.getDistance();
        List<List<Double>> centroids = this.getCentroids();
        int position = 0;
        double lowestDistance = distance.calculateDistance(centroids.get(position), sample);

        for (int i = 1; i < centroids.size(); i++) {
            double distanceI = distance.calculateDistance(centroids.get(i), sample);
            if (distanceI < lowestDistance) {
                lowestDistance = distanceI;
                position = i;
            }
        }
        return position;
    }
}
