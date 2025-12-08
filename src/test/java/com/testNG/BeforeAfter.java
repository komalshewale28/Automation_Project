package com.testNG;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class BeforeAfter {

	@BeforeMethod
	public void setup() {
		System.out.println("Setup before each test");
	}

	@Test
	void testLogin() {
		System.out.println("Test case 1: Login functionality");
	}

	@Test
	public void testLogout() {
		System.out.println("Test case 2: Logout functionality");

	}
}
