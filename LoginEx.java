package com.examples;

import java.util.Scanner;

public class LoginEx {

	public static void main(String[] args) {
		final String username="ABC";
		final String passWord="abc123";
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Username:");
		String userName=sc.nextLine();
		System.out.println("Enter Password:");
		String password=sc.nextLine();
		
		if(username.equals(userName) && passWord.equals(password))
		{
			System.out.println("You have loged in successfully");
		}
		else
		{
			System.out.println("Wrong input");
		}
		
	}

}
