package com.examples;

import java.util.Scanner;

public class VowelsEx {
    //to count the number of vowels and consonants from the string
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name:");
		String name=sc.nextLine();
		
		int vowelCount=0;
		int consonantcount=0;
		name=name.toLowerCase(); //lowercase the given string to compare vowels
		for(int i=0; i<name.length();i++) //check the length of name
		{
			char ch=name.charAt(i); //points the index of character from the name
			
			if ((ch >= 'a' && ch <= 'z')) 
			{
				if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u')
				{
					vowelCount++; //increment the count of vowels present in the string
				}
				else
				{
					consonantcount++;
				}
			}
		}
			System.out.println("Count of vowels in string is:"+vowelCount);
			System.out.println("Count of consonant in string is:"+consonantcount);
	}

}
