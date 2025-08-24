package com.movie;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.movie.entity.Movie;
import com.movie.serviceimpl.MovieDAO;

@Component
public class Admin {
	
	@Autowired
	private Movie m;
	
	@Autowired
	private MovieDAO mdao;
	
	public void adminOps() {
		Scanner sc=new Scanner(System.in);
		int choice;
		System.out.println("Enter The AdminId");
		String id=sc.nextLine();
		System.out.println("Enter The Password");
		String pass=sc.nextLine();
		
		boolean flag=true;
		
		while(flag) {
			if(id.equals("Kapila")&&pass.equals("Kapila@123")) {
				System.out.println("----------------\nWelCome Admin\n------------------------");
				
				System.out.println("1:Add A New Movie");
				System.out.println("2:Exit");
				
				try {
					choice=sc.nextInt();
					sc.nextLine();
					
					switch(choice) {
					case 1:{
						System.out.println("Enter The Movie Name");
						String name=sc.nextLine();
						int t_no;
						System.out.println("Enter The Available Ticket");
						try {
							 t_no=sc.nextInt();
							sc.nextLine();
							
							m.setName(name);
							m.setTickets(t_no);
							
							mdao.addNewMovie(m);
							
						}catch(Exception ex) {
							System.out.println("Plese Enter Number Value");
							sc.nextLine();
						}
						
					}break;
					
					case 2:{
						flag=false;
						break;
					}
					default : System.out.println("Wrong Input");
					
					}
					
					
				}catch(Exception e) {
					System.out.println("Plese Chose 1or2");
					sc.nextLine();
				}
				
			}else {
				System.out.println("Wrong Login Credentials");
			}
		}
		
		
	}

}
