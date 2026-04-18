package es.uji.al438641_al435305.machinelearning;

import java.util.List;

public class ManhattanDistance implements Distance {
    public double calculateDistance (List<Double> element1, List<Double> element2) {
        double distance = 0.0;

        for(int i = 0; i < element1.size(); i++)
            distance += Math.abs(element1.get(i) - element2.get(i));

        return distance;
    }
}
