package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.serviceimpl.MovieDAO;
import com.movie.serviceimpl.TicketDAO;

@Component
public class User {
	
	@Autowired
	private MovieDAO mdao;
	
	@Autowired
	private TicketDAO tdao;
	
	public void userOps() {
		boolean flag=true;
		int choice;
		Scanner sc=new Scanner(System.in);
		
		while(flag) {
			System.out.println("---------------\nWelCome User\n------------------");
			System.out.println("1:Check Ticket Availability");
			System.out.println("2:Book The Ticket");
			System.out.println("3:Exit");
			
			try {
				choice=sc.nextInt();
				sc.nextLine();
				
				switch(choice) {
				case 1:{
					mdao.checkAllMovie();
					break;
				}
				case 2:{
					System.out.println("Enter The Movie Name");
					String name=sc.nextLine();
					System.out.println("Enter The Number Of Tickets");
					name=name.toLowerCase();
					
					int num;
					
					try {
						num=sc.nextInt();
						sc.nextLine();
						
						try {
							mdao.checkMovieByNameAndCount(name, num);
							 mdao.updateMovie(name, num);
						}catch(Exception e) {
							System.out.println("Plese Chose A valid movie");
						}
						
						
					}catch(Exception ex) {
						System.out.println("Plese Enter A Valid Number");
						sc.nextLine();
					}
				}
				
				}
				
			}catch(Exception e) {
				System.out.println("Plese enter 1or2");
				sc.nextLine();
			}
		}
		
		
	}

}
