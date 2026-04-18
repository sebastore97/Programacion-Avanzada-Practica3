package es.uji.al438641_al435305.machinelearning;

import es.uji.al438641_al435305.caracteristicas.RowWithLabel;
import es.uji.al438641_al435305.caracteristicas.TableWithLabels;
import java.util.List;

public class KNN implements Algorithm<TableWithLabels, List<Double>, Integer> {
    private TableWithLabels dataTraining;
    private Distance distance;

    public KNN (Distance distance) {
        this.distance = distance;
    }

    @Override
    public void train(TableWithLabels data) {
        this.dataTraining = data;
    }

    public TableWithLabels getDataTraining() {
        return this.dataTraining;
    }

    public Distance getDistance() {
        return this.distance;
    }

    @Override
    public Integer estimate(List<Double> sample) {
        Distance distance = this.getDistance();
        TableWithLabels dataTraining = this.getDataTraining();
        int totalSamples = dataTraining.getRowCount();

        RowWithLabel rowFirst = dataTraining.getRowAt(0);
        double lowestDistance = distance.calculateDistance(rowFirst.getData(), sample);
        String labelLowest = rowFirst.getLabel();

        for (int sampleX = 1; sampleX < totalSamples; sampleX++) {
            RowWithLabel row = dataTraining.getRowAt(sampleX);
            double distanceTypeX = distance.calculateDistance(row.getData(), sample);
            if (distanceTypeX < lowestDistance) {
                lowestDistance = distanceTypeX;
                labelLowest = row.getLabel();
            }
        }

        return dataTraining.getLabelAsInteger(labelLowest);
    }
}
