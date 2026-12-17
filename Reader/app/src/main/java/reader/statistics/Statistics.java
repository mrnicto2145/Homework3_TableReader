package reader.statistics;

import java.util.Map;

import reader.model.Address;

/**
 * Summary statistics of one directory file. Instances are immutable.
 *
 * <p>The maps are passed through {@link Map#copyOf(Map)}. For maps that are
 * already unmodifiable, such as those built by {@link StatisticsCollector},
 * this returns the same instance without copying; a modifiable map passed
 * from outside is copied, so the record cannot be changed afterwards.
 *
 * @param duplicates     records that occur more than once, with the number
 *                       of occurrences
 * @param floorsByCity   distribution of unique buildings by floor count
 *                       for each city
 * @param invalidRecords number of records skipped because they could not
 *                       be interpreted
 */
public record Statistics(Map<Address, Integer> duplicates,
                         Map<String, FloorDistribution> floorsByCity,
                         long invalidRecords) {

    /**
     * Creates statistics, protecting the maps from outside modification.
     *
     * @throws IllegalArgumentException if {@code invalidRecords} is negative
     */
    public Statistics {
        duplicates = Map.copyOf(duplicates);
        floorsByCity = Map.copyOf(floorsByCity);
        if (invalidRecords < 0) {
            throw new IllegalArgumentException("invalidRecords must not be negative: " + invalidRecords);
        }
    }
}
