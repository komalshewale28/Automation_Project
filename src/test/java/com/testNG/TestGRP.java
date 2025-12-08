package com.testNG;

import org.testng.annotations.Test;

public class TestGRP {

	@Test(groups = "Smoke")
	void TestCase1() {

		System.out.println("Smoke Testing");
	}

	@Test(groups = "Sanity")
	void TestCase2() {

		System.out.println("SanityTesting");
	}

	@Test(groups = "Regression")
	void TestCase3() {

		System.out.println("Regression Testing");
	}

	@Test(groups = "Smoke")
	void TestCase4() {

		System.out.println("Smoke Testing");
	}

	@Test(groups = "Sanity")
	void TestCase5() {

		System.out.println("Sanity Testing");
	}

	@Test(groups = "Regression")
	void TestCase6() {

		System.out.println("Regression Testing");
	}

	@Test(groups = "Smoke")
	void TestCase7() {

		System.out.println("Smoke Testing");
	}

	@Test(groups = "Smoke")
	void TestCase9() {

		System.out.println("Smoke Testing");
	}

	@Test(groups = "Smoke")
	void TestCase10() {

		System.out.println("Smoke Testing");
	}

	@Test(groups = "Smoke")
	void TestCase11() {

		System.out.println("Smoke Testing");
	}

}
