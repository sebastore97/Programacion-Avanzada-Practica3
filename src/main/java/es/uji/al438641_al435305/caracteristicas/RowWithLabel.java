package es.uji.al438641_al435305.caracteristicas;

import java.util.List;

public class RowWithLabel extends Row {
        private final String label;  // *

        public RowWithLabel(List<Double> data, String label) {
            super(data);        // Constructor de Row
            this.label = label;
        }

        public String getLabel() {
            return this.label;
        }
}
