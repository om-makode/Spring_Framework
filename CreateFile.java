package com.FileHandlingExamples;

import java.io.File;
import java.io.IOException;

public class CreateFile {

	public static void main(String[] args) throws IOException {
		
		//Create a file named demo.txt in a specific directory. If the file already exists, print "File already exists"; 
		//otherwise, create it and print "File created".
		
		File file = new File("../Hello2/om1234.txt");
		
		if(!file.exists()) {
			file.createNewFile();
			System.out.println("File Created");
		}else {
			System.out.println("File already exists");
		}
		

	}

}
