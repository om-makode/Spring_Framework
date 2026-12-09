package com.FileHandlingExamples;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

	public static void main(String[] args) throws IOException {
		
		File file = new File("../Hello2/om123.txt");
		if(!file.exists())
		{
			file.createNewFile();
			System.out.println("File Created");
		}
		else {
			System.out.println("File Already Exist");
		}
		
		
		FileWriter fr = new FileWriter(file,true);
		fr.write("New line added");
		fr.close();
		System.out.println("New line added");
		
		
	}

}
