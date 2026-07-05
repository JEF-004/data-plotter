import org.apache.poi.ss.usermodel.*;
import org.jfree.data.xy.XYSeries;

import java.io.File;

public class XMLReader {

    private String filePath;
    private String XAxis;
    private String YAxis;
    private XYSeries series;

    public XMLReader(String filePath) {
        this.filePath = filePath;
        try {this.series = readXMLFile();}
        catch (Exception e){
            System.out.println("Die Excel-Datei konnte nicht gelesen werden!");
            System.err.println(e.getMessage());
        }
    }

    private XYSeries readXMLFile() throws Exception {
        XYSeries series = new XYSeries("Experimental Data");

        try (Workbook workbook = WorkbookFactory.create(new File(this.filePath))) {
            Sheet sheet = workbook.getSheetAt(0);

            this.XAxis = sheet.getRow(1).getCell(0).getStringCellValue();
            this.YAxis = sheet.getRow(1).getCell(1).getStringCellValue();

            // Start in row 2, row 1 Axis-Title, row 0 describtion
            for (int i = 2; i <= sheet.getLastRowNum(); i++){
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Cell cellX = row.getCell(0);
                Cell cellY = row.getCell(1);

                if (cellX != null && cellY != null){
                    double x = cellX.getNumericCellValue();
                    double y = cellY.getNumericCellValue();
                    series.add(x, y);
                }
            }
        }
        return series;
    }

    public XYSeries getSeries(){ return this.series; }
    public String getXAxis(){ return this.XAxis; }
    public String getYAxis(){ return this.YAxis; }
}
