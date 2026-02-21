package TestNG_FrameWork;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;


public class personalLoan {

	
	@Parameters({"URLLink"})
	@Test
	public void personalLoanLogin(String company) {

		System.out.println("Login ");
		System.out.println(company);

	}
	@Test(dataProvider= "getData")
	public void personalLoan(String UName , String Password) {

		System.out.println("i bought personal loan ");
		System.out.println(UName);
		System.out.println(Password);
	}

	@Test(groups= {"smoke"}) 
	public void personalLoanLogout() {

		System.out.println("logout ");
	}
	
	@DataProvider
	public Object[][] getData() {
		
		Object[][] data = new Object[2][2];
		
		data[0][0] = "1st username";
		data[0][1] = "password";
		
		data[1][0] = "2ndUsername";
		data[1][1] = "2nd Password";
		return data;
		
	}

}
