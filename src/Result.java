import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Result {
    private final List<Integer> itemNumbers;
    private final List<Integer> quantities;
    private final List<Integer> itemWeights;
    private final List<Integer> itemValues;
    private final int totalValue;
    private final int totalWeight;
    private final int capacity;

    public Result(List<Integer> itemNumbers, List<Integer> quantities, List<Integer> itemWeights, List<Integer> itemValues,
                  int totalValue, int totalWeight, int capacity) {
        this.itemNumbers = Collections.unmodifiableList(new ArrayList<>(itemNumbers));
        this.quantities = Collections.unmodifiableList(new ArrayList<>(quantities));
        this.itemWeights = Collections.unmodifiableList(new ArrayList<>(itemWeights));
        this.itemValues = Collections.unmodifiableList(new ArrayList<>(itemValues));
        this.totalValue = totalValue;
        this.totalWeight = totalWeight;
        this.capacity = capacity;
    }

    public List<Integer> getItemNumbers() {
        return itemNumbers;
    }

    public List<Integer> getQuantities() {
        return quantities;
    }

    public List<Integer> getItemWeights() {
        return itemWeights;
    }

    public List<Integer> getItemValues() {
        return itemValues;
    }

    public int getTotalValue() {
        return totalValue;
    }

    public int getTotalWeight() {
        return totalWeight;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < itemNumbers.size(); i++) {
            for (int j = 0; j < quantities.get(i); j++) {
                builder.append("No: ").append(itemNumbers.get(i))
                        .append(" v: ").append(itemValues.get(i))
                        .append(" w: ").append(itemWeights.get(i))
                        .append(System.lineSeparator());
            }
        }
        builder.append("Weight: ").append(totalWeight).append(System.lineSeparator());
        builder.append("Value: ").append(totalValue);
        return builder.toString();
    }
}

