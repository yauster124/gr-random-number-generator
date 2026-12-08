package gr_random_number_generator.service;

import gr_random_number_generator.dto.Interval;

import java.util.concurrent.ThreadLocalRandom;

public class RandomNumberGenerator {

    public long generate(Interval range, Interval excludedRange) {
        long totalCount = range.max() - range.min() + 1;
        long excludedCount = excludedRange.max() - excludedRange.min() + 1;
        long validCount = range.length() - excludedRange.length();

        if (validCount <= 0) {
            throw new IllegalArgumentException("Excluded range must be within total range");
        }

        long randomIndex = ThreadLocalRandom.current().nextLong(validCount);

        long randomNumber = range.min() + randomIndex;

        if (randomNumber >= excludedRange.min()) {
            randomNumber += excludedCount;
        }

        return randomNumber;
    }
}
