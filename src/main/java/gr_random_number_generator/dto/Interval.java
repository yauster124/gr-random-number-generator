package gr_random_number_generator.dto;

public record Interval(int min, int max) {

    public Interval {
        if (max < min) {
            throw new IllegalArgumentException("Maximum cannot be less than minimum");
        }
    }

    public long length() {
        return (long) max - min + 1;
    }
}
