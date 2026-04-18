package es.uji.al438641_al435305.machinelearning;

import java.util.List;

public class EuclideanDistance implements Distance {
    public double calculateDistance(List<Double> element1, List<Double> element2) {
        double distance = 0.0;

        for (int i = 0; i < element1.size(); i++)
            distance += Math.pow(element1.get(i) - element2.get(i), 2);

        return Math.sqrt(distance);
    }

}
