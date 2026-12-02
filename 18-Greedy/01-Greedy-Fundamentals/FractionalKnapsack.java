import java.util.Arrays;
import java.util.Comparator;

/** Fractional knapsack: items can be split, so sort by value/weight ratio. */
public class FractionalKnapsack {
    static class Item {
        final double value;
        final double weight;

        Item(double value, double weight) {
            if (!Double.isFinite(value) || !Double.isFinite(weight)
                    || value < 0 || weight <= 0) {
                throw new IllegalArgumentException(
                        "Item values must be finite; weight must be positive.");
            }
            double ratio = value / weight;
            if (!Double.isFinite(ratio) || (value > 0 && ratio == 0.0)) {
                throw new IllegalArgumentException(
                        "Positive value-to-weight ratios must be representable as finite doubles.");
            }

            this.value = value;
            this.weight = weight;
        }
    }

    // Time: O(n log n); auxiliary space: O(n) for the sorted copy.
    public static double maxValue(Item[] items, double capacity) {
        if (items == null || !Double.isFinite(capacity) || capacity < 0) {
            throw new IllegalArgumentException(
                    "Capacity must be finite and nonnegative; items must not be null.");
        }

        Item[] copy = items.clone();
        for (Item item : copy) {
            if (item == null) {
                throw new IllegalArgumentException("Item cannot be null.");
            }
        }

        Arrays.sort(copy,
                Comparator.comparingDouble((Item item) -> item.value / item.weight)
                        .reversed());

        double total = 0;
        for (Item item : copy) {
            if (capacity == 0) {
                break;
            }

            double amount = Math.min(capacity, item.weight);
            double ratio = item.value / item.weight;
            double fraction = amount / item.weight;
            double addedValue;

            if (amount == item.weight) {
                // Preserve the exact stored value for a whole item.
                addedValue = item.value;
            } else if (fraction >= Double.MIN_NORMAL) {
                // A normal fraction is safe to scale by the item's value.
                addedValue = fraction * item.value;
            } else {
                // Zero or subnormal fractions lose too much relative precision.
                addedValue = amount * ratio;
            }

            // This detects IEEE-754 overflow; very small additions may still round away.
            double nextTotal = total + addedValue;
            if (!Double.isFinite(nextTotal)) {
                throw new ArithmeticException("Computed total is not finite.");
            }

            total = nextTotal;
            capacity -= amount;
        }

        return total;
    }

    public static void main(String[] args) {
        Item[] items = {new Item(60, 10), new Item(100, 20), new Item(120, 30)};
        System.out.println(maxValue(items, 50)); // 240.0
    }
}
