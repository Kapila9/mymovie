package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Main {
	
	@Autowired
	private Admin admin;
	
	@Autowired
	private User user;
	
	public void start() {
		
		Scanner sc=new Scanner(System.in);
		boolean flag=true;
		while(flag) {
		System.out.println("WelCome To BookMyMovie\n-----------------------------------");
		System.out.println("1:Login As Admin");
		System.out.println("2:Login As User");
		System.out.println("3:Exit");
		int choice;
		try {
			choice=sc.nextInt();
			sc.nextLine();
			
			switch(choice) {
			case 1:{
				admin.adminOps();
				break;
			}
			
			
			case 2:user.userOps();
			break;
			
			case 3:System.out.println("Thanks For Choosing Us");
			flag=false;
			break;
			
			default : System.out.println("Wrong Input");
			}
		}catch(Exception e) {
			sc.nextLine();
			System.out.println("Plese Choice 1or2");
			
		}
	}

  }
}
