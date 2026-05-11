package com.academyflow.controllers;

import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.XYChart;

public class OverviewController {
    @FXML private LineChart<String, Number> revenueChart;
    @FXML private BarChart<String, Number> studentChart;

    @FXML
    public void initialize() {
        populateCharts();
    }

    private void populateCharts() {
        // Mock data for Revenue Flow
        XYChart.Series<String, Number> revenueSeries = new XYChart.Series<>();
        revenueSeries.getData().add(new XYChart.Data<>("Jan", 4500));
        revenueSeries.getData().add(new XYChart.Data<>("Feb", 5200));
        revenueSeries.getData().add(new XYChart.Data<>("Mar", 4800));
        revenueSeries.getData().add(new XYChart.Data<>("Apr", 6100));
        revenueSeries.getData().add(new XYChart.Data<>("May", 5900));
        revenueSeries.getData().add(new XYChart.Data<>("Jun", 7200));
        revenueChart.getData().add(revenueSeries);

        // Mock data for Student Growth
        XYChart.Series<String, Number> studentSeries = new XYChart.Series<>();
        studentSeries.getData().add(new XYChart.Data<>("W1", 12));
        studentSeries.getData().add(new XYChart.Data<>("W2", 18));
        studentSeries.getData().add(new XYChart.Data<>("W3", 15));
        studentSeries.getData().add(new XYChart.Data<>("W4", 22));
        studentChart.getData().add(studentSeries);
    }
}
