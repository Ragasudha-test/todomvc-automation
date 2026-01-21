package com.cognizant.utils;

public class ExtentLogger {

	private ExtentLogger() {
	}

	// store current step name
	private static ThreadLocal<String> currentStep = new ThreadLocal<>();

	public static void setStep(String step) {
		currentStep.set(step);
	}

	public static String getStep() {
		return currentStep.get();
	}

	public static void logStep(String step) {
		setStep(step);
	}

	public static void logPass(String message) {
		ExtentTestManager.getTest().pass(message);
	}

	public static void logFail(String message) {
		ExtentTestManager.getTest().fail(message);
	}
}
