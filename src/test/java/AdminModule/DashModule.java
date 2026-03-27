package AdminModule;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.crm.BaseClass.HomePageBase;
import com.crm.pom.DashboardPage;



public class DashModule extends HomePageBase{
	
	

	  @Test
	    public void verifyDashboardPage() {

	        DashboardPage dashboard = new DashboardPage();
	        dashboard.isDashboardDisplayed();

	        Assert.assertTrue(
	            dashboard.isDashboardDisplayed(),"Dashboard not displayed" );
	    }
	}


