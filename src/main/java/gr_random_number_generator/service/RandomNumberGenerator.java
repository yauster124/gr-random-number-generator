
package gr_random_number_generator.service;

import gr_random_number_generator.dto.Interval;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RandomNumberGenerator {

    private final List<Interval> allowedRanges;
    private final List<Long> cumulativeSizes;
    private final long totalAllowed;

    public RandomNumberGenerator(Interval range, List<Interval> excludedRanges) {

        excludedRanges = new ArrayList<>(excludedRanges);
        excludedRanges.sort(Comparator.comparingInt(Interval::min));

        allowedRanges = new ArrayList<>();
        cumulativeSizes = new ArrayList<>();

        long currNum = range.min();
        long totalAllowed = 0;

        for (Interval interval : excludedRanges) {
            if (interval.min() > range.max()) {
                break;
            }

            if (interval.min() > currNum) {
                allowedRanges.add(
                        new Interval((int) currNum, interval.min() - 1)
                );

                totalAllowed += interval.min() - currNum;
                cumulativeSizes.add(totalAllowed);
            }

            currNum = Math.max(currNum, (long) interval.max() + 1);
        }

        if (currNum <= range.max()) {
            allowedRanges.add(
                    new Interval((int) currNum, range.max())
            );

            totalAllowed += range.max() - currNum + 1;
            cumulativeSizes.add(totalAllowed);
        }

        if (totalAllowed == 0) {
            throw new IllegalArgumentException("No allowed numbers");
        }

        this.totalAllowed = totalAllowed;
    }

    public int nextInt() {
        long randomIndex = ThreadLocalRandom.current()
                .nextLong(totalAllowed);

        return binarySearch(randomIndex);
    }

    private int linearSearch(long index) {
        for (Interval interval : allowedRanges) {
            long intervalLength =
                    (long) interval.max() - interval.min() + 1;

            if (index < intervalLength) {
                return (int) (interval.min() + index);
            }

            index -= intervalLength;
        }

        throw new IllegalArgumentException("Invalid index");
    }

    private int binarySearch(long index) {
        int left = 0;
        int right = cumulativeSizes.size() - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (index < cumulativeSizes.get(mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        long previousSize = left == 0
                ? 0
                : cumulativeSizes.get(left - 1);

        long offset = index - previousSize;

        return (int) (allowedRanges.get(left).min() + offset);
    }
}
