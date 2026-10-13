package AutodeskClassesTest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import AutodeskClassesPage.AutodeskResyncProjectPage;
import CompantLevelClassesPage.GlobalData;

public class AutodeskResyncProjectTest extends GlobalData {

	@Test(priority = 1)
	public void AutodeskProjectResync() throws InterruptedException {

		Initialize();
		LoginCredentials();
		selectAutodeskProject();

		AutodeskResyncProjectPage resync = new AutodeskResyncProjectPage(driver);

		resync.gotoSetting();

		String beforeStatus = driver.findElement(By.id("syncStatusView")).getText().trim();

		System.out.println("Before Sync : " + beforeStatus);

		resync.clickSyncCompleteProject();

		boolean syncStarted = false;

		while (true) {

			try {

				String status = driver.findElement(By.id("syncStatusView")).getText().trim();

				System.out.println("Current Status : " + status);

				// Sync has started
				if (status.equalsIgnoreCase("Syncing")) {
					syncStarted = true;
				}

				// Sync completed
				if (syncStarted && status.equalsIgnoreCase("Connected")) {

					Assert.assertEquals(status, "Connected");
					System.out.println("Project Sync Completed.");

					break;
				}

			} catch (Exception e) {
				// Ignore exceptions while page reloads
				System.out.println("Waiting for page to reload...");
			}

			Thread.sleep(10000); // Check every 5 seconds
		}

		driver.quit();
	}
}
