package es.uji.al438641_al435305.caracteristicas;
import java.util.Map;
import java.util.HashMap;
public class TableWithLabels extends Table {

    private Map<String, Integer> labelsToIndex;
    private String labelClass;

    public TableWithLabels() {
        super();
        this.labelsToIndex = new HashMap<>();
    }

    public String getLabelClass() {
        return this.labelClass;
    }

    public void setLabelClass(String label) {
        this.labelClass = label;
    }

    @Override
    public RowWithLabel getRowAt(int numRow) {
        return (RowWithLabel) super.getRowAt(numRow);
    }

    public Integer getLabelAsInteger(String label) {
        if (!this.labelsToIndex.containsKey(label))
            this.labelsToIndex.put(label, this.labelsToIndex.size());

        return this.labelsToIndex.get(label);
    }

    public void addRow(RowWithLabel rowWithLabel) {
        super.addRow(rowWithLabel);
        String label = rowWithLabel.getLabel();
        Integer numLabel = this.getLabelAsInteger(label);
        this.labelsToIndex.put(label, numLabel);
    }
}
