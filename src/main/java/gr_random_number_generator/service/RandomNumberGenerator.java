package gr_random_number_generator.service;

import gr_random_number_generator.dto.Interval;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class RandomNumberGenerator {

    public long generate(Interval range, List<Interval> excludedRanges) {
        excludedRanges.sort(Comparator.comparingInt(Interval::min));

        List<Interval> allowedIntervals = new ArrayList<>();

        int currNum = range.min();
        long totalAllowed = 0;
        for (Interval interval : excludedRanges) {
            if (interval.min() > range.max()) {
                break;
            }

            if (interval.min() > currNum) {
                allowedIntervals.add(new Interval(currNum, interval.min() - 1));
                totalAllowed += interval.min() - currNum;
            }

            currNum = Math.max(currNum, interval.max());
        }

        if (currNum <= range.max()) {
            allowedIntervals.add(new Interval(currNum, range.max()));
            totalAllowed += range.max() - currNum + 1;
        }

        long randomIndex = ThreadLocalRandom.current().nextLong(totalAllowed);

        for (Interval interval : allowedIntervals) {
            long intervalLength = interval.max() - interval.min() + 1;

            if (randomIndex < intervalLength) {
                return interval.min() + randomIndex;
            }

            randomIndex -= intervalLength;
        }

        throw new IllegalArgumentException("Invalid index");
    }
}
