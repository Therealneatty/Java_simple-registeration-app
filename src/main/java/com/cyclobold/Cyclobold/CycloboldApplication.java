package com.cyclobold.Cyclobold;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CycloboldApplication {

	public static void main(String[] args) {
	ConfigurableApplicationContext  context =  SpringApplication.run(CycloboldApplication.class, args);
    Starter starter = context.getBean(Starter.class);
	Login login = context.getBean(Login.class);
	UserRegister register = context.getBean(UserRegister.class);

	 register.registerUser();

	String username = login.getUsername();
	String password = login.getPassword();

	Boolean result = login.checkCredentials(username, password);

	if(!result){
		System.out.println("invalid Username/paswword combination");
	}
	else{
		starter.loadHomepage();
	}

System.out.println(username);


	// System.out.println(starter.SayHello());
	// System.out.println(login.getLogin());
		// var starter = new Starter();
		// String welcomeMessage = starter.SayHello();
		// System.out.println(welcomeMessage);

	}

}
