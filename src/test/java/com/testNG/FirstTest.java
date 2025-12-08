package com.testNG;

import org.testng.annotations.Test;

public class FirstTest {

	@Test(priority = 1)
	void TestNg() {
		System.out.println("TestNG is working!");
	}

	@Test(priority = 2, enabled = true)
	void Home() {
		System.out.println("Home Page");
	}

	@Test(priority = 3)
	void Register() {

		System.out.println("Register User");
	}

	@Test(priority = 4)
	void Login() {
		System.out.println("Login");
	}

	@Test(priority = 5)
	void Dashboard() {
		System.out.println("Welcome To Dashboard");
	}

	@Test(priority = 6)
	void Logout() {
		System.out.println("Logout");
	}
}
