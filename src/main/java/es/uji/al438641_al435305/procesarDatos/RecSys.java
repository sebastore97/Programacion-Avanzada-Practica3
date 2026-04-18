package es.uji.al438641_al435305.procesarDatos;

import es.uji.al438641_al435305.caracteristicas.Table;
import es.uji.al438641_al435305.excepciones.LikedItemNotFoundException;
import es.uji.al438641_al435305.machinelearning.Algorithm;
import java.util.ArrayList;
import java.util.List;

public class RecSys {
    private Algorithm<? extends Table, List<Double>, Integer> algorithm;
    private List<String> names;
    private List<Integer> clusterAssignments;

    public RecSys(Algorithm<? extends Table, List<Double>, Integer> algorithm) {
        this.algorithm = algorithm;
    }

    public Algorithm<? extends Table, List<Double>, Integer> getAlgorithm() {
        return this.algorithm;
    }

    public List<String> getNames() {
        return this.names;
    }

    public List<Integer> getClusterAssignments() {
        return this.clusterAssignments;
    }

    public void setNames(List<String> names) {
        this.names = names;
    }

    public void setClusterAssignments(List<Integer> clusterAssignments) {
        this.clusterAssignments = clusterAssignments;
    }

    public void train (Table trainData) {
        ((Algorithm<Table, List<Double>, Integer>) this.getAlgorithm()).train(trainData);
    }

    public void initialise(Table testData, List<String> testItemsNames) {
        Algorithm<Table, List<Double>, Integer> alg = (Algorithm<Table, List<Double>, Integer>) this.getAlgorithm();
        List<Integer> estimations = new ArrayList<>();

        for (int row = 0 ; row < testData.getRowCount(); row++)
            estimations.add(alg.estimate(testData.getRowAt(row).getData()));

        this.setNames(testItemsNames);
        this.setClusterAssignments(estimations);
    }

    public List<String> recommend(String nameLikedItem, int numRecommendations) throws LikedItemNotFoundException {
        List<String> result = new ArrayList<>(numRecommendations);
        int index = this.getNames().indexOf(nameLikedItem);

        if (index < 0)
            throw new LikedItemNotFoundException(nameLikedItem);

        int cluster = this.getClusterAssignments().get(index);

        for (int i = 0, flag = 0; i < this.getClusterAssignments().size() && flag != numRecommendations; i++)
            if (this.getClusterAssignments().get(i) == cluster && !this.getNames().get(i).equals(nameLikedItem)) {
                result.add(this.getNames().get(i));
                flag++;
            }

        return result;
    }
}
