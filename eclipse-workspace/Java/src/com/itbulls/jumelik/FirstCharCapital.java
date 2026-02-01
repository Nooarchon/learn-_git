package com.itbulls.jumelik;

import java.util.Scanner;

public class FirstCharCapital {
	/* public static final String INPUT_DATA = "Login;Name;Email" + System.lineSeparator() +
			"peterson;Chris Peterson;peterson@outlook.com" + System.lineSeparator() +
			"james;Derek James;james@gmail.com" + System.lineSeparator() +
			"jackson;Walter Jackson;jackson@gmail.com" + System.lineSeparator() +
			"gregory;Mike Gregory;gregory@yahoo.com";
	
	public static void main(String[] args) {
		System.out.println("===== Convert 1 demo =====");
		System.out.println(convert1(INPUT_DATA));
		System.out.println("===== Convert 2 demo =====");
		System.out.println(convert2(INPUT_DATA)); 	}
	
	public static String convert1(String input) {
		String result = "";
		String[] lines = input.split(System.lineSeparator());
		for (int i = 1; i < lines.length; i++) {
			String[] wordsInLine = lines[i].split(";");
			result += wordsInLine[0] + " ==> " + wordsInLine[2] + System.lineSeparator(); } return result; 	}
	
	public static String convert2(String input) {
		String result = new String();
		String[] lines = input.split(System.lineSeparator());
		for (int i = 1; i < lines.length; i++) {
			String[] wordsInLine = lines[i].split(";");
			result += wordsInLine[1] + " (email: " + wordsInLine[2] + ")" + System.lineSeparator(); } return result; 	} 	*/
	
	
	  public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.print("Please, enter any text: ");
			String userInput = sc.nextLine();
			
			
			System.out.println(firstCharToTitleCase(userInput));
		}

	  public static String firstCharToTitleCase(String string) {
			char[] chars = string.toLowerCase().toCharArray();
			boolean found = false;
			for (int i = 0; i < chars.length; i++) {
				if (!found && Character.isLetter(chars[i])) {
					chars[i] = Character.toUpperCase(chars[i]);
					found = true;
				} else if (Character.isWhitespace(chars[i])) {
					found = false;
				}
			}
			return String.valueOf(chars);
		}

}
