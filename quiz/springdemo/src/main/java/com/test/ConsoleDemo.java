package com.test;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class ConsoleDemo implements CommandLineRunner{

	@Override
	public void run(String... args) throws Exception {
		System.out.println("Command Line Application");
		System.out.println("Started running");
	}

}
