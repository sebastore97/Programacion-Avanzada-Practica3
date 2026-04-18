package es.uji.al438641_al435305.machinelearning;

import es.uji.al438641_al435305.caracteristicas.RowWithLabel;
import es.uji.al438641_al435305.caracteristicas.TableWithLabels;
import java.util.List;

public class KNN implements Algorithm<TableWithLabels, List<Double>, Integer> {
    private TableWithLabels dataTraining;

    @Override
    public void train(TableWithLabels data) {
        this.dataTraining = data;
    }

    public TableWithLabels getDataTraining() {
        return this.dataTraining;
    }

    @Override
    public Integer estimate(List<Double> sample) {
        TableWithLabels dataTraining = this.getDataTraining();
        int totalSamples = dataTraining.getRowCount();

        RowWithLabel rowFirst = dataTraining.getRowAt(0);
        double lowestDistance = EuclideanDistance.calculateEuclideanDistance(rowFirst.getData(), sample);
        String labelLowest = rowFirst.getLabel();

        for (int sampleX = 1; sampleX < totalSamples; sampleX++) {
            RowWithLabel row = dataTraining.getRowAt(sampleX);
            double euclidianDistance = EuclideanDistance.calculateEuclideanDistance(row.getData(), sample);
            if (euclidianDistance < lowestDistance) {
                lowestDistance = euclidianDistance;
                labelLowest = row.getLabel();
            }
        }

        return dataTraining.getLabelAsInteger(labelLowest);
    }
}
