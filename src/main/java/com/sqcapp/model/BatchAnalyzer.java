package com.sqcapp.model;

import java.util.List;

import org.apache.commons.math3.distribution.TDistribution;

public class BatchAnalyzer {

    private double mean;
    private double stdDev;
    private int sampleSize;
    private double lowerBound;
    private double upperBound;

    public void analyze(List<Double> samples, double target, double confidenceLevel) {
        this.sampleSize = samples.size();
        this.mean = calculateMean(samples);
        this.stdDev = calculateStdDev(samples, mean);

        // t critical value
        TDistribution tDist = new TDistribution(sampleSize - 1);
        double alpha = 1 - confidenceLevel;
        double tValue = tDist.inverseCumulativeProbability(1 - alpha / 2);

        double margin = tValue * (stdDev / Math.sqrt(sampleSize));
        lowerBound = mean - margin;
        upperBound = mean + margin;
    }

    private double calculateMean(List<Double> samples) {
        return samples.stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }

    private double calculateStdDev(List<Double> samples, double mean) {
        double variance = samples.stream()
                .mapToDouble(v -> Math.pow(v - mean, 2))
                .sum() / (samples.size() - 1);
        return Math.sqrt(variance);
    }

    public boolean isAccepted(double target) {
        return target >= lowerBound && target <= upperBound;
    }

    // Getters
    public double getMean() { return mean; }
    public double getStdDev() { return stdDev; }
    public int getSampleSize() { return sampleSize; }
    public double getLowerBound() { return lowerBound; }
    public double getUpperBound() { return upperBound; }
}
