package com.creational.factory_pattern;

public class TestFactory {

	public static void main(String[] args) {
		
		Notification notification = NotificationFactory.createNotification("email");
		notification.send();
		
			
		
	}

}
