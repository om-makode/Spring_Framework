package com.FileHandlingExamples;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FilesList {
	public static void main(String []args) throws IOException {
		Files.list(Paths.get(".")).forEach(System.out::println);
		
	}

}
