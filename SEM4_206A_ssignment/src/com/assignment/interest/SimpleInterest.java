package com.assignment.interest;

public class SimpleInterest {
	private double principle;
	private double rate;
	private float duration;
	
	public SimpleInterest(double principle, double rate, float duration) {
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
	
	public double getSimpleInterest() {
		return (this.principle * this.rate * this.duration) / 100;
	}
	
}
