package presents;

import java.util.Arrays;

public class Present {
    private Sweet[] sweets = new Sweet[0];

    public void addSweet(Sweet sweet) {
        if (sweet == null) return;
        sweets = Arrays.copyOf(sweets, sweets.length + 1);
        sweets[sweets.length - 1] = sweet;
    }

    public double calculateTotalWeight() {
        double total = 0;
        for (Sweet s : sweets) {
            total += s.getWeight();
        }
        return total;
    }

    public Sweet[] filterSweetsBySugarRange(double minSugarWeight, double maxSugarWeight) {
        int count = 0;
        for (Sweet s : sweets) {
            if (s.getSugarWeight() >= minSugarWeight && s.getSugarWeight() <= maxSugarWeight) {
                count++;
            }
        }

        Sweet[] result = new Sweet[count];
        int index = 0;
        for (Sweet s : sweets) {
            if (s.getSugarWeight() >= minSugarWeight && s.getSugarWeight() <= maxSugarWeight) {
                result[index++] = s;
            }
        }
        return result;
    }

    public Sweet[] getSweets() {
        // Return a copy that does not contain nulls
        return Arrays.copyOf(sweets, sweets.length);
    }
}