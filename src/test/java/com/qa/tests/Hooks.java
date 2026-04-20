package com.qa.tests;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;

public class Hooks {
	
	@Before(value = "@Smoke", order = 1)
	public void beforeHook1() {
		System.out.println("This is before hook 1..");
	}
	
	@Before(order = 2)
	public void beforeHook2() {
		System.out.println("This is before hook 2..");
	}
	
	@After(order = 1)
	public void afterHook1() {
		System.out.println("This is after hook 1..");
	}
	
	@After(order = 2)
	public void afterHook2() {
		System.out.println("This is after hook 2..");
	}
	
	@BeforeAll
	public static void beforeALL() {
		System.out.println("This is before ALL..");
	}
	
	@AfterAll
	public static void afterALL() {
		System.out.println("This is after ALL..");
	}

}
