package TestNG_FrameWork;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class homeLoan {

	@Test(groups= {"smoke"})
	public void homeLoanOneLac() {

		System.out.println("1 Lac loan i don't want i need more money");

	}
 
	@AfterMethod
	public void homeLoanTwotoFiveLac() {

		System.out.println("1  to  5 lac loan i need ");
	}

	@BeforeMethod
	public void homeLoanMoreFive() {

		System.out.println("i need more than five lac");
	}

}
