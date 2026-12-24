package com.client.VTiger.Organization;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.Client.VTiger.genericUtility.BaseClass;

public class ContactTest{
	@Test(priority = 1)
	public void createContactTest()
	{
		System.out.println("create contact test method");
		Assert.fail();
	}
	@Test(priority = 2)
	public void updateContactTest()
	{
		System.out.println("update contact test method");
	}
	@Test(priority = 3)
	public void getContactTest()
	{
		System.out.println("get contact test method");
	}
	@Test
	public void deleteContactTest()
	{
		System.out.println("delete contact test method");
	}
	@Test(dependsOnMethods = "t2")
	public void t1()
	{
		System.out.println("T1 update");
	}
	@Test
	public void t2()
	{
		System.out.println("T2 update");
		Assert.fail();
	}
}
