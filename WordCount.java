package com.FileHandlingExamples;

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class WordCount {

	public static void main(String[] args) throws IOException{
		
		File file = new File("../Hello2/om123.txt");
		Scanner sc = new Scanner(file);
		int count = 0;
		
		while(sc.hasNextLine()) {
			String line = sc.nextLine();
			String arr[] = line.split(" ");
			for(String s: arr) {
				count++;
			}
		}
		System.out.println(count);
		
		
		
//----------------------------------------------------------------------------------------------------------------------------------------------
		

		
	}

}
