package com.smartbanking.testrunner;

import com.smartbanking.stepdef.SmartBanking_Stepdef;

public class Test_Run extends SmartBanking_Stepdef {

	public static void main(String[] args) 
	{
		Test_Run obj = new Test_Run();
		obj.Login();
		obj.Account();

	}

}
