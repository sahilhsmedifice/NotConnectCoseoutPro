package utilities;


import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import CompantLevelClassesPage.GlobalData;



public class TestListener implements ITestListener {



    ExtentReports extent =
            ExtentManager.getReportInstance();



    ExtentTest test;
   


    int passCount = 0;

    int failCount = 0;

    int skipCount = 0;



    List<String> testDetails =
            new ArrayList<>();



    // Execution time variables

    long startTime;

    long endTime;





    @Override
    public void onStart(ITestContext context) {



        // Start execution timer

        startTime =
                System.currentTimeMillis();




        // Delete old screenshots

        File folder =
                new File("Screenshots");



        File[] files =
                folder.listFiles();



        if (files != null) {


            for (File file : files) {


                file.delete();


            }

        }


    }








    @Override
    public void onTestStart(ITestResult result) {



        test =
                extent.createTest(
                        result.getMethod()
                        .getMethodName()
                );

    

    }








    @Override
    public void onTestSuccess(ITestResult result) {



        test.pass(
                "Test Passed"
        );



        passCount++;




        testDetails.add(
                result.getMethod()
                .getMethodName()
                + "::PASS"
        );

      
        
    }










    @Override
    public void onTestFailure(ITestResult result) {



        test.fail(
                "Test Failed"
        );


        test.fail(
                result.getThrowable()
        );




        String screenshotPath =
                ScreenshotUtil.captureScreenshot(
                        GlobalData.driver,
                        result.getMethod()
                        .getMethodName()
                );




        try {


            test.addScreenCaptureFromPath(
                    System.getProperty("user.dir")
                    + "/"
                    + screenshotPath
            );


        }
        catch(Exception e) {


            e.printStackTrace();


        }






        failCount++;




        testDetails.add(
                result.getMethod()
                .getMethodName()
                + "::FAIL"
        );

      
        
    }









    @Override
    public void onTestSkipped(ITestResult result) {



        test.skip(
                "Test Skipped"
        );



        skipCount++;




        testDetails.add(
                result.getMethod()
                .getMethodName()
                + "::SKIPPED"
        );

  


    }









    @Override
    public void onFinish(ITestContext context) {



        // End execution timer

        endTime =
                System.currentTimeMillis();





        long duration =
                endTime - startTime;





        long hours =
                duration /
                (1000 * 60 * 60);





        long minutes =
                (duration /
                (1000 * 60)) % 60;





        long seconds =
                (duration /
                1000) % 60;






        String executionTime =
                String.format(
                        "%02d:%02d:%02d",
                        hours,
                        minutes,
                        seconds
                );






        System.out.println(
                "Execution Duration : "
                + executionTime
        );







        // Flush Extent Report

        extent.flush();







        System.out.println(
                "PDF Test Details : "
                + testDetails
        );







        String pdfPath =
                System.getProperty("user.dir")
                + "/Reports/TestExecutionReport.pdf";







        PDFReportGenerator.generateReport(

                pdfPath,

                passCount,

                failCount,

                skipCount,

                executionTime,

                testDetails

        );



    }



}