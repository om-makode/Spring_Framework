package com.FileHandlingExamples;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class WriteIntoFile {

	public static void main(String[] args) throws IOException {
		File file = new File("../Hello2/om123.txt");
		
		FileWriter fr = new FileWriter(file,true);
		fr.write("\nHello Om\n");
		fr.close();
		System.out.println("Written Successfully");
		
	}

}
