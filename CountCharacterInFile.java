package com.FileHandlingExamples;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class CountCharacterInFile {

	public static void main(String[] args) throws IOException {
		
		Path p = Paths.get("../Hello2/om123.txt");
		long count = Files.lines(p).flatMapToInt(line -> line.chars()).filter(s -> s == 'a' || s == 'A').count();
		
		System.out.println(count);
		
		
//----------------------------------------------------------------------------------------------------------------------------------------
		
//		List<String> li = Files.lines(Paths.get("../Hello2/om123.txt")).filter(str -> str.toLowerCase().contains("a")).collect(Collectors.toList());
//		int count = 0;
//		
//		for(String s : li) {			
//			for(int i=0;i<s.length();i++) {
//				if(s.charAt(i)=='a'||s.charAt(i)=='A') {
//					count++;
//					System.out.println(s);
//				}
//			}
//		}
//		System.out.println(count);
	}

}
