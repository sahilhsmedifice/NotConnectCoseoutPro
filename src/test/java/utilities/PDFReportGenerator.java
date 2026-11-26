package utilities;


import java.io.File;
import java.util.List;


import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;

import com.itextpdf.layout.Document;

import com.itextpdf.layout.element.AreaBreak;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;

import com.itextpdf.io.image.ImageDataFactory;



public class PDFReportGenerator {



public static void generateReport(

        String pdfPath,

        int pass,

        int fail,

        int skip,

        String executionTime,

        List<String> testDetails) {



try {



File file =
        new File(pdfPath);



file.getParentFile().mkdirs();



PdfWriter writer =
        new PdfWriter(file);



PdfDocument pdf =
        new PdfDocument(writer);



Document document =
        new Document(pdf);





// ============================
// PAGE 1
// ============================



document.add(
        new Paragraph(
        "CloseoutPro - Not Connected Project & Autodesk Project Automation Test Execution Report"
        )
        .setBold()
);




document.add(
        new Paragraph(
        "Application : Closeout-Pro"
        )
);



document.add(
        new Paragraph(
        "Framework : Selenium + TestNG"
        )
);



document.add(
        new Paragraph(
        "Browser : Google Chrome"
        )
);



// Execution Duration Added

document.add(
        new Paragraph(
        "Execution Duration : " + executionTime
        )
);



document.add(
        new Paragraph(" ")
);





// ============================
// EXECUTION SUMMARY
// ============================


document.add(
        new Paragraph(
        "Execution Summary"
        )
        .setBold()
);




Table summary =
        new Table(4);



summary.addCell("Total Tests");
summary.addCell("Passed");
summary.addCell("Failed");
summary.addCell("Skipped");



summary.addCell(
        String.valueOf(pass + fail + skip)
);


summary.addCell(
        String.valueOf(pass)
);


summary.addCell(
        String.valueOf(fail)
);


summary.addCell(
        String.valueOf(skip)
);



document.add(summary);






document.add(
        new Paragraph(" ")
);






// ============================
// BAR CHART
// ============================


document.add(
        new Paragraph(
        "Test Execution Status"
        )
        .setBold()
);





String chartPath =
        BarChartGenerator.generateBarChart(
                pass,
                fail,
                skip
        );





if(chartPath != null) {



Image chartImage =
        new Image(
        ImageDataFactory.create(chartPath)
        );



chartImage.scaleToFit(
        450,
        300
);



document.add(chartImage);



}








// ============================
// PAGE 2
// ============================


document.add(
        new AreaBreak()
);





document.add(
        new Paragraph(
        "Test Execution Details"
        )
        .setBold()
);






float[] columnWidths =
{
        350F,
        100F
};




Table details =
        new Table(columnWidths);






Cell header1 =
        new Cell()
        .add(
        new Paragraph("Test Name")
        );



Cell header2 =
        new Cell()
        .add(
        new Paragraph("Status")
        );



header1.setBold();

header2.setBold();



header1.setTextAlignment(
        TextAlignment.CENTER
);



header2.setTextAlignment(
        TextAlignment.CENTER
);



header1.setPadding(8);

header2.setPadding(8);




header1.setBackgroundColor(
        ColorConstants.LIGHT_GRAY
);



header2.setBackgroundColor(
        ColorConstants.LIGHT_GRAY
);




details.addCell(header1);

details.addCell(header2);







for(String detail : testDetails) {



String[] data =
        detail.split("::");



if(data.length < 2) {

    continue;

}





Cell testNameCell =
        new Cell()
        .add(
        new Paragraph(data[0])
        );



testNameCell.setPadding(8);



details.addCell(testNameCell);






Paragraph status =
        new Paragraph(data[1]);



Cell statusCell =
        new Cell()
        .add(status);



statusCell.setPadding(8);



statusCell.setTextAlignment(
        TextAlignment.CENTER
);




if(data[1].equalsIgnoreCase("PASS")) {



statusCell.setBackgroundColor(
        ColorConstants.GREEN
);



status.setFontColor(
        ColorConstants.WHITE
);



}

else if(data[1].equalsIgnoreCase("FAIL")) {



statusCell.setBackgroundColor(
        ColorConstants.RED
);



status.setFontColor(
        ColorConstants.WHITE
);



}

else {



statusCell.setBackgroundColor(
        ColorConstants.ORANGE
);



status.setFontColor(
        ColorConstants.WHITE
);



}



details.addCell(statusCell);



}





details.setWidth(450);



document.add(details);






document.close();




System.out.println(
        "PDF Report Created Successfully"
);



}


catch(Exception e) {


System.out.println(
        "PDF Generation Failed"
);


e.printStackTrace();


}



}



}