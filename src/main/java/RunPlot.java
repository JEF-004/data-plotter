import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.axis.NumberTickUnit;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.XYPlot;
import org.jfree.chart.renderer.xy.XYLineAndShapeRenderer;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;
import java.awt.geom.Ellipse2D;
import java.io.File;
import static java.lang.Math.floor;

public static void main(String[] args){
    try {
        // Change manually!
        String excelPath = "C:\\Users\\jarno\\OneDrive\\Desktop\\Uni\\FS27\\PhysikPraktikum1\\Plot\\TestData.xlsx";
        String outputPath = "C:\\Users\\jarno\\OneDrive\\Desktop\\Uni\\FS27\\PhysikPraktikum1\\lab_report_graph_test.png"; // for Windows
        // String outputPath = "/Users/YourName/Desktop/lab_report_graph.png"; example for MAC
        String titleName = "Test Graph";
        AxisScale axisScale = AxisScale.lin; // lin, log
        double[] xAxisRange = {0.0, 30.0};
        double[] yAxisRange = {0.0, 200.0};

        // No need to change!
        XMLReader reader = new XMLReader(excelPath);
        XYSeries dataSeries = reader.getSeries();
        String xAxisTitle = reader.getXAxis();
        String yAxisTitle = reader.getYAxis();

        RunPlot plot = new RunPlot(dataSeries, outputPath, titleName, xAxisRange, yAxisRange, xAxisTitle, yAxisTitle, axisScale);

    } catch (Exception e) {
        e.printStackTrace();
    }
}


public static class RunPlot {

    public RunPlot(XYSeries dateSeries, String outputPath, String titleName, double[] xAxisRange,
                   double[] yAxisRange, String xAxisTitle, String yAxisTitle, AxisScale scale) throws Exception{
        XYSeriesCollection dataset = new XYSeriesCollection(dateSeries);
        JFreeChart chart = ChartFactory.createXYLineChart(titleName, xAxisTitle, yAxisTitle, dataset,
                PlotOrientation.VERTICAL, true, true , false);

        XYPlot plot = chart.getXYPlot();

        //Physics standard
        XYLineAndShapeRenderer renderer = new XYLineAndShapeRenderer();
        renderer.setSeriesLinesVisible(0, true);
        renderer.setSeriesShapesVisible(0, true);

        double size = 4.0; // Datepoint size
        double offset = -size / 2.0;

        Ellipse2D.Double circleShape = new Ellipse2D.Double(offset, offset, size, size);

        renderer.setSeriesShape(0, circleShape);
        plot.setRenderer(renderer);

        // --- ADJUSTING THE SCALES ---
        // Configure X-Axis (Horizontal)
        NumberAxis xAxis = (NumberAxis) plot.getDomainAxis();
        xAxis.setRange(xAxisRange[0], xAxisRange[1]); // Set exact bounds manually
        xAxis.setTickUnit(new NumberTickUnit(floor((xAxisRange[1] - xAxisRange[0]) / 10))); // Grid lines

        // Configure Y-Axis (Vertical)
        NumberAxis yAxis = (NumberAxis) plot.getRangeAxis();
        yAxis.setRange(yAxisRange[0], yAxisRange[1]); // Set exact bounds manually
        yAxis.setTickUnit(new NumberTickUnit(floor((yAxisRange[1] - yAxisRange[0]) / 10))); // Grid lines

        if (scale.equals(AxisScale.log))
            plot.setRangeAxis(new org.jfree.chart.axis.LogAxis("Force (N)"));

        // Save chart to disk as a PNG image for your report
        ChartUtils.saveChartAsPNG(new File(outputPath), chart, 800, 600);
    }
}
