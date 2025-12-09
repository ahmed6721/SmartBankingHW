package com.smartbanking.pagefactory;

public class SmartBanking_PageFactory {
	
	private String URL = "file:///C:/Users/akrth/Desktop/IT%20Batch%2044/qa_online%20Banking%20monthly_yearly%20statement%20-bug%20fixed.html";
	
    private String Username = "Batch44";
	
	private String Username_xpath = "username";
	
	private String Password = "student123@";
	
	private String Password_xpath = "password";
	
	private String Login_xpath ="//*[@value='Login']";
	
	private String Logout_xpath ="//*[@id='logoutButton']";
	
	private String Account_xpath ="//*[@id='accountButton']";
	
	private String row_xpath ="//table/tbody/tr";
	
	private String col_tagName = "td";

	public String getCol_tagName() {
		return col_tagName;
	}

	
	public String getRow_xpath() {
		return row_xpath;
	}
	
	
	public String getURL() {
		return URL;
	}

	public String getUsername() {
		return Username;
	}

	public String getUsername_xpath() {
		return Username_xpath;
	}

	public String getPassword() {
		return Password;
	}

	public String getPassword_xpath() {
		return Password_xpath;
	}

	public String getLogin_xpath() {
		return Login_xpath;
	}

	public String getLogout_xpath() {
		return Logout_xpath;
	}

	public String getAccount_xpath() {
		return Account_xpath;
	}

	
	
	

}
