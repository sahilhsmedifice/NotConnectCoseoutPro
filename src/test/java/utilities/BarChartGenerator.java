package utilities;


import java.awt.Color;
import java.io.File;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.data.category.DefaultCategoryDataset;



public class BarChartGenerator {


    public static String generateBarChart(
            int pass,
            int fail,
            int skip) {


        try {


            DefaultCategoryDataset dataset =
                    new DefaultCategoryDataset();



            // Create separate series for different colors

            dataset.addValue(
                    pass,
                    "PASS",
                    "Execution"
            );


            dataset.addValue(
                    fail,
                    "FAIL",
                    "Execution"
            );


            dataset.addValue(
                    skip,
                    "SKIPPED",
                    "Execution"
            );





            // Horizontal Bar Chart

            JFreeChart chart =
                    ChartFactory.createBarChart(
                            "Test Execution Status",
                            "Count",
                            "Status",
                            dataset
                    );





            CategoryPlot plot =
                    chart.getCategoryPlot();





            // Remove decimal values

            NumberAxis rangeAxis =
                    (NumberAxis) plot.getRangeAxis();


            rangeAxis.setStandardTickUnits(
                    NumberAxis.createIntegerTickUnits()
            );






            // Bar Colors

            BarRenderer renderer =
                    (BarRenderer) plot.getRenderer();



            // PASS Green

            renderer.setSeriesPaint(
                    0,
                    Color.GREEN
            );



            // FAIL Red

            renderer.setSeriesPaint(
                    1,
                    Color.RED
            );



            // SKIPPED Orange

            renderer.setSeriesPaint(
                    2,
                    Color.ORANGE
            );






            // Display count value on bars

            renderer.setDefaultItemLabelsVisible(true);


            renderer.setDefaultItemLabelGenerator(
                    new StandardCategoryItemLabelGenerator()
            );







            String path =
                    System.getProperty("user.dir")
                    + "/test-output/bar-chart.png";





            ChartUtils.saveChartAsPNG(
                    new File(path),
                    chart,
                    700,
                    400
            );




            return path;



        }
        catch(Exception e) {


            e.printStackTrace();

            return null;

        }


    }


}