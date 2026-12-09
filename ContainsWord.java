package com.FileHandlingExamples;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class ContainsWord {

	public static void main(String[] args) throws IOException {
		
//		---------------------------------------------------------------------------------------------------------------

		
//		File file = new File("../Hello2/om123.txt");
//		
//		Scanner sc = new Scanner(file);
//		int count=0;
//		
//		while(sc.hasNextLine()) {
//			String str = sc.nextLine();
//			if(str.toLowerCase().contains("java")){
//				count++;
//				System.out.println(str);
//			}
//		}
//		System.out.println(count);
//		
		
		
//		---------------------------------------------------------------------------------------------------------------
		
		
//		Path p = Paths.get("../Hello2/om123.txt");
//		long count = Files.lines(p).filter(str -> str.toLowerCase().contains("java")).count();
//		
//		System.out.println(count);
		
//		---------------------------------------------------------------------------------------------------------------
		
		
		
//		long count = Files.lines(Paths.get("../Hello2/om123.txt")).filter(str -> str.toLowerCase().contains("a")).count();
//		
//		System.out.println(count);
		
//-------------------------------------------------------------------------------------------------------------------------------------------------------		

//		List<String> li = Files.lines(Paths.get("../Hello2/om123.txt")).filter(str -> str.toLowerCase().contains("om")).collect(Collectors.toList());
//		
//		System.out.println(li);
		
		
//----------------------------------------------------------------------------------------------------------------------------------------------------


	}

}
