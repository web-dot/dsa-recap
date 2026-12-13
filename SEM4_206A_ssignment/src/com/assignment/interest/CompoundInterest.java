package com.assignment.interest;

public class CompoundInterest {
	private double principle;
	private double rate;
	private float duration;
	

	public CompoundInterest(double principle, double rate, float duration) {
		this.principle = principle;
		this.rate = rate;
		this.duration = duration;
	}
	
	public double getPrinciple() {
		return principle;
	}

	public void setPrinciple(double principle) {
		this.principle = principle;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}
	
	public float getDuration() {
		return duration;
	}

	public void setDuration(float duration) {
		this.duration = duration;
	}
	
	public double getCompoundInterest() {
		double amount = principle * Math.pow((1 + rate / 100), duration);
		return amount - principle;
	}
	
	public double getAmount() {
		return principle * Math.pow((1 + rate / 100), duration);
	}
}
