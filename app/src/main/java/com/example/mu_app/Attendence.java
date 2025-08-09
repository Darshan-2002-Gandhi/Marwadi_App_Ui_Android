package com.example.mu_app;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.YAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import java.util.ArrayList;

public class Attendence extends AppCompatActivity {

    @Override

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendence);
        BarChart barChart = findViewById(R.id.barChart);

        // Data values for each category
        float[] labValues = {100,90,92,100,100};   // CNET has Lab
        float[] theoryValues = {89,90, 93,88, 100};  // CNET has no Theory
        float[] workshopValues = {0, 0, 0, 0, 0};    // No workshops

        String[] labels = {"CN", "PYP", "MP", "CS", "CNET"};

        ArrayList<BarEntry> labEntries = new ArrayList<>();
        ArrayList<BarEntry> theoryEntries = new ArrayList<>();
        ArrayList<BarEntry> workshopEntries = new ArrayList<>();

        for (int i = 0; i < labels.length; i++) {
            labEntries.add(new BarEntry(i, labValues[i]));
            theoryEntries.add(new BarEntry(i, theoryValues[i]));
            workshopEntries.add(new BarEntry(i, workshopValues[i]));
        }

        // Creating datasets
        BarDataSet labSet = new BarDataSet(labEntries, "Lab");
        labSet.setColor(Color.rgb(0, 103, 172));

        BarDataSet theorySet = new BarDataSet(theoryEntries, "Theory");
        theorySet.setColor(Color.rgb(68, 157, 68));

        BarDataSet workshopSet = new BarDataSet(workshopEntries, "Workshop");
        workshopSet.setColor(Color.rgb(128,0,128));

        BarData barData = new BarData(labSet, theorySet, workshopSet);
        barChart.setData(barData);

        // Adjust bar width and spacing
        float groupSpace = 0.4f;  // Increased to prevent overlapping
        float barSpace = 0.05f;   // Space between bars
        float barWidth = 0.25f;   // Width of each bar
        barData.setBarWidth(barWidth);
        barChart.groupBars(-0.5f, groupSpace, barSpace); // Fix alignment

        // Configure X-axis
        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new com.github.mikephil.charting.formatter.IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setGranularity(1f);
        xAxis.setCenterAxisLabels(true);
        xAxis.setAxisMinimum(-0.5f);
        xAxis.setAxisMaximum(labels.length - 0.5f);

        // Configure Y-axis
        YAxis leftAxis = barChart.getAxisLeft();
        leftAxis.setAxisMinimum(0f);
        barChart.getAxisRight().setEnabled(false);

        // Configure legend
        Legend legend = barChart.getLegend();
        legend.setEnabled(true);

        barChart.setFitBars(true); // Ensures bars are correctly sized
        barChart.invalidate();
    }
}