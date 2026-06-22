import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Problem {
    private final int numberOfTypes;
    private final Long seed;
    private final int lowerBound;
    private final int upperBound;
    private final List<Integer> weights;
    private final List<Integer> values;

    private static class Item {
        private final int index;
        private final int weight;
        private final int value;

        private Item(int index, int weight, int value) {
            this.index = index;
            this.weight = weight;
            this.value = value;
        }

        private double getRatio() {
            return (double) value / (double) weight;
        }
    }

    public Problem(int numberOfTypes, long seed, int lowerBound, int upperBound) {
        this(numberOfTypes, Long.valueOf(seed), lowerBound, upperBound);
    }

    public Problem(int numberOfTypes, int lowerBound, int upperBound) {
        this(numberOfTypes, null, lowerBound, upperBound);
    }

    private Problem(int numberOfTypes, Long seed, int lowerBound, int upperBound) {
        if (numberOfTypes <= 0) {
            throw new IllegalArgumentException("Liczba rodzajów przedmiotów musi być dodatnia.");
        }
        if (lowerBound > upperBound) {
            throw new IllegalArgumentException("Dolny zakres nie może być większy od górnego.");
        }

        this.numberOfTypes = numberOfTypes;
        this.seed = seed;
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
        this.weights = new ArrayList<>(numberOfTypes);
        this.values = new ArrayList<>(numberOfTypes);

        Random random = seed == null ? new Random() : new Random(seed);
        for (int i = 0; i < numberOfTypes; i++) {
            this.weights.add(generateRandomInRange(random, lowerBound, upperBound));
            this.values.add(generateRandomInRange(random, lowerBound, upperBound));
        }
    }

    private int generateRandomInRange(Random random, int lowerBound, int upperBound) {
        return random.nextInt(upperBound - lowerBound + 1) + lowerBound;
    }

    public int getNumberOfTypes() {
        return numberOfTypes;
    }

    public Long getSeed() {
        return seed;
    }

    public int getLowerBound() {
        return lowerBound;
    }

    public int getUpperBound() {
        return upperBound;
    }

    public List<Integer> getWeights() {
        return Collections.unmodifiableList(weights);
    }

    public List<Integer> getValues() {
        return Collections.unmodifiableList(values);
    }

    public Result Solve(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Pojemność plecaka nie może być ujemna.");
        }

        List<Item> items = new ArrayList<>(numberOfTypes);
        for (int i = 0; i < numberOfTypes; i++) {
            items.add(new Item(i, weights.get(i), values.get(i)));
        }

        Collections.sort(items, new Comparator<Item>() {
            @Override
            public int compare(Item first, Item second) {
                int ratioCompare = Double.compare(second.getRatio(), first.getRatio());
                if (ratioCompare != 0) {
                    return ratioCompare;
                }

                int valueCompare = Integer.compare(second.value, first.value);
                if (valueCompare != 0) {
                    return valueCompare;
                }

                return Integer.compare(first.weight, second.weight);
            }
        });

        List<Integer> itemNumbers = new ArrayList<>();
        List<Integer> quantities = new ArrayList<>();
        List<Integer> itemWeights = new ArrayList<>();
        List<Integer> itemValues = new ArrayList<>();
        int totalValue = 0;
        int totalWeight = 0;
        int remainingCapacity = capacity;

        for (Item item : items) {
            if (remainingCapacity == 0) {
                break;
            }

            int quantity = remainingCapacity / item.weight;
            if (quantity <= 0) {
                continue;
            }

            int itemWeight = quantity * item.weight;
            int itemValue = quantity * item.value;

            itemNumbers.add(item.index);
            quantities.add(quantity);
            itemWeights.add(item.weight);
            itemValues.add(item.value);
            totalWeight += itemWeight;
            totalValue += itemValue;
            remainingCapacity -= itemWeight;
        }

        return new Result(itemNumbers, quantities, itemWeights, itemValues, totalValue, totalWeight, capacity);
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < numberOfTypes; i++) {
            if (i > 0) {
                builder.append(System.lineSeparator());
            }
            builder.append("No: ").append(i)
                    .append(" v: ").append(values.get(i))
                    .append(" w: ").append(weights.get(i));
        }
        return builder.toString();
    }
}

