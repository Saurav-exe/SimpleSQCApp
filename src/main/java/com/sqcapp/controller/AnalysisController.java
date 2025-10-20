package com.sqcapp.controller;

import com.sqcapp.model.BatchAnalyzer;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVRecord;

import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class AnalysisController {

    @FXML
    private Label verdictLabel;

    @FXML
    private Label explanationLabel;

    @FXML
    private Label summaryLabel;

    @FXML
    private Button analyzeButton;

    @FXML
    private void onAnalyzeCSV() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Filled Sample CSV File");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("CSV Files", "*.csv"));
        File file = fileChooser.showOpenDialog(analyzeButton.getScene().getWindow());

        if (file == null) return;

        try (FileReader reader = new FileReader(file)) {
            Iterable<CSVRecord> records = CSVFormat.DEFAULT.withFirstRecordAsHeader().parse(reader);
            List<Double> samples = new ArrayList<>();
            double target = 0;
            double confidence = 0;

            for (CSVRecord record : records) {
                String targetVal = record.get("Target Value");
                String confLevel = record.get("Confidence Level");
                String sampleVal = record.get("Sample Value");

                target = Double.parseDouble(targetVal);
                confidence = parseConfidence(confLevel);

                if (sampleVal != null && !sampleVal.isBlank()) {
                    samples.add(Double.parseDouble(sampleVal));
                }
            }

            if (samples.size() < 2) {
                verdictLabel.setText("❌ Not enough samples.");
                return;
            }

            BatchAnalyzer analyzer = new BatchAnalyzer();
            analyzer.analyze(samples, target, confidence);
            boolean accepted = analyzer.isAccepted(target);

            String verdictText = accepted ? "VERDICT: ACCEPTED ✅" : "VERDICT: REJECTED ❌";
            verdictLabel.setText(verdictText);

            String reason = accepted
                    ? String.format("Your target %.2f is INSIDE the %.0f%% confidence interval [%.3f, %.3f]. Process ON TARGET.",
                    target, confidence * 100, analyzer.getLowerBound(), analyzer.getUpperBound())
                    : String.format("Your target %.2f is OUTSIDE the %.0f%% confidence interval [%.3f, %.3f]. Process OFF TARGET.",
                    target, confidence * 100, analyzer.getLowerBound(), analyzer.getUpperBound());

            explanationLabel.setText(reason);

            summaryLabel.setText(String.format("Sample Size: %d   Mean: %.3f   StdDev: %.3f",
                    analyzer.getSampleSize(), analyzer.getMean(), analyzer.getStdDev()));

        } catch (Exception e) {
            verdictLabel.setText("❌ Error analyzing CSV: " + e.getMessage());
        }
    }

    private double parseConfidence(String confLevel) {
        switch (confLevel) {
            case "90%": return 0.90;
            case "95%": return 0.95;
            case "99%": return 0.99;
            default: return 0.95;
        }
    }
}
