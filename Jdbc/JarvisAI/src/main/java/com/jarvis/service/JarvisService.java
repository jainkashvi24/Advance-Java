
package com.jarvis.service;

public class JarvisService {

	public String processCommand(String command) {

		String answer = "";

		if (command.equalsIgnoreCase("hello")) {

			answer = "Hello! How can I help you?";

		} else if (command.equalsIgnoreCase("what is your name")) {

			answer = "I am JARVIS, your personal AI assistant.";

		} else if (command.equalsIgnoreCase("time")) {

			answer = "Current time: " + java.time.LocalTime.now();

		} else {

			answer = "Sorry! I don't understand this command.";
		}

		return answer;
	}
}
