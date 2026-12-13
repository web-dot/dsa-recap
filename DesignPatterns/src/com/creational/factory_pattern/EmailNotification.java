package com.creational.factory_pattern;

public class EmailNotification implements Notification {

	@Override
	public void send() {
		System.out.println("Send email");
	}
}
