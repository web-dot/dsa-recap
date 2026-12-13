package com.creational.factory_pattern;

public class NotificationFactory {

	public static Notification createNotification(String type) {
		
		if(type.equals("email")) {
			return new EmailNotification();
		}
		if(type.equals("sma")) {
			return new SmsNotification();
		}
		
		throw new IllegalArgumentException("Unknown type");
	}
}
