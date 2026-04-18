package es.uji.al438641_al435305.machinelearning;

import es.uji.al438641_al435305.caracteristicas.Table;

public interface Algorithm <T extends Table, C, X> {
    void train(T t);
    X estimate(C c);
}
