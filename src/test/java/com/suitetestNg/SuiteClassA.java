package com.suitetestNg;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SuiteClassA {
	@BeforeTest
	public void beforeTest() {
		System.out.println("Executed before <test> tag in XML");
	}

	@Test
	void Test1() {
		System.out.println("Testcase 1");
	}

	@Test
	void Test2() {
		System.out.println("Testcase 2");
	}

	@Test
	void Test3() {
		System.out.println("Testcase 3");
	}

	@Test
	void Test4() {
		System.out.println("Testcase 4");
	}
}
