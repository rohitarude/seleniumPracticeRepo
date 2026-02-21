package TestNG_FrameWork;


import org.testng.annotations.Test;

import junit.framework.Assert;

public class carLoan {

	@Test(enabled = false)
	public void carLoanLogin() {

		System.out.println("login car loan account for checking details");
	}

	@Test(groups= {"smoke"})
	public void carLoanLogout() {
		System.out.println("logout car loan acccount ");
		
		
	}

	@Test(timeOut = 40000)
	public void carLoanTyre() {

		System.out.println("cars tyres loan are weast  ");
		Assert.assertTrue(false);
	}
	@Test
	public void carLoanEngine() {
		System.out.println("cars Engine loan i don't want ");

	}

	@Test(groups= {"smoke"})
	public void carLoanParts() {
		System.out.println("can you give me loan on cars parts ");
	}

}
