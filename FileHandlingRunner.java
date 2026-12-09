package com.FileHandlingExamples;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class FileHandlingRunner {
	
	//--------------------------------------------------------Create Folder--------------------------------
	public static void folderCreater(String path) {
		File f = new File(path);
		
		if(!f.exists()) {
			f.mkdir();
			System.out.println("Folder Created");
			
		}
		else {
			System.out.println("Already exist");
		}
	}
	
	//--------------------------------------------------------Create Nested Folders--------------------------------
	public static void nestedFolderCreater(String path) {
		File f = new File(path);
		
		if(!f.exists()) {
			f.mkdirs();
			System.out.println("Nested Folders Created");
			
		}
		else {
			System.out.println("Already exist");
		}
	}
	
	//--------------------------------------------------------Rename Folder--------------------------------

	public static void renameFolder(String oldPath,String newPath) {
		File oldFolder = new File(oldPath);
		File newFolder = new File(newPath);

	if(oldFolder.exists()) {
			
			oldFolder.renameTo(newFolder);
			System.out.println("Folder Renamed");
		}
	else {
		System.out.println("No Old Path Present");
	}
	}

	//--------------------------------------------------------Delete the Folder--------------------------------
	
	public static void deleteFolder(String path) {
		File file = new File(path);
		
		if(file.exists()) {
			file.delete();
			System.out.println("Folder Deleted Successfully");
		}
		else {
			System.out.println("Folder not Present");
		}
	}
	

	//--------------------------------------------------------list Of Files in Folder--------------------------------
 public static void listOfFilesInFolder(String path) {
	 File file = new File(path);
	 
	 for(File f : file.listFiles())
	 {
		 System.out.println(f);
	 }
 }
	//--------------------------------------------------------Create File--------------------------------
	public static void fileCreater(String path) throws IOException {
		File f = new File(path);
		
		if(!f.exists()) {
			f.createNewFile();
			System.out.println("File Created");
			
		}
		else {
			System.out.println("Already exist");
		}
	}
	
	//--------------------------------------------------------Delete File--------------------------------
	
	public static void deleteFile(String filePath){
		File file = new File(filePath);
		
		file.delete();
		System.out.println("File Deleted Successfully");
	
	}
	
	
	//--------------------------------------------------------Delete Folder and Files inside that folder--------------------------------
	
	public static void deleteFilesAndFolder(String path) {
		File file = new File(path);
		
		for(File f : file.listFiles()) {
			
			f.delete();
		}
		file.delete();
		
		System.out.println("Files and Folder Deleted Successfully");
		
	}
	
	//--------------------------------------------------------Write Data into the File--------------------------------	
	
	public static void fileWriter(String path) throws IOException {
		
		FileWriter fileWriter = new FileWriter(path,true);    //Without true it only replace same data everytime (no new data added)
		
		fileWriter.write("Hello Om How are you?");
		fileWriter.close();
		
		System.out.println("Msg Written Successfully");
	}

	
	//--------------------------------------------------------Read Data from the File--------------------------------	

public static void fileReader(String path) throws FileNotFoundException {
	
	File file = new File(path);
	Scanner sc = new Scanner(file);

	
	
	while(sc.hasNextLine()) {
		String line = sc.nextLine();
		System.out.println(line);
		
	}
	sc.close();
}
//--------------------------------------------------------Read Data from the File using Stream--------------------------------	


public static void readFileData(String path) throws IOException {
	Path pathToRead = Paths.get(path);
	
	Files.lines(pathToRead).filter(str -> str.contains("a")).forEach(System.out::println);

	long count = Files.lines(pathToRead).filter(str -> str.contains("a")).count();
	System.out.println(count);
}




	public static void main(String args[]) throws IOException {
		
		//--------------------------------------------------------Create Folder--------------------------------	
		
//	folderCreater("/home/next/eclipse-workspace/FileHandling/om2");
		

	//--------------------------------------------------------Create Nested Folders--------------------------------	
	
	
//	nestedFolderCreater("/home/next/eclipse-workspace/FileHandling/om2/hello/om/hello");

		
		
		
		//--------------------------------------------------------Rename Folder--------------------------------
			
//	renameFolder("/home/next/eclipse-workspace/FileHandling/Hello","/home/next/eclipse-workspace/FileHandling/om");
		
	
		
		
		
		//--------------------------------------------------------Delete the Folder--------------------------------
	
// Only Works if Folder is empty 		
//	deleteFolder("/home/next/eclipse-workspace/FileHandling/om");
	
		
		
		
		
		
			//--------------------------------------------------------Create File--------------------------------

//		fileCreater("/home/next/eclipse-workspace/FileHandling/om2/file4.txt");
	
		
		
		
		
		//--------------------------------------------------------Show List Of Files present in folder--------------------------------

//	listOfFilesInFolder("/home/next/eclipse-workspace/FileHandling/om2");	
	
		
		
		
		
		//--------------------------------------------------------Delete the File--------------------------------

//		deleteFile("/home/next/eclipse-workspace/FileHandling/om2/file3.txt");
		
		
		
		
		
		
		//--------------------------------------------------------Delete Folder and Files inside that folder--------------------------------

//		deleteFilesAndFolder("/home/next/eclipse-workspace/FileHandling/om2");
		
		
		
		//--------------------------------------------------------Write Data into the File--------------------------------	

		
//	fileWriter("/home/next/eclipse-workspace/FileHandling/om2/file4.txt");
	
	
		
		//--------------------------------------------------------Read Data from the File--------------------------------	

	
//	fileReader("/home/next/eclipse-workspace/FileHandling/om2/file4.txt");
		
		//--------------------------------------------------------Read Data from the File using Stream--------------------------------	

	
//		readFileData("/home/next/eclipse-workspace/FileHandling/om2/file4.txt");

		
		
//--------------------------------------------------------------------------------------
	
		
//	File f = new File("../Hello2/om.txt");
//	f.createNewFile();
	
//	FileWriter fr = new FileWriter("../Hello2/om.txt",true);
//	fr.write("Hello Om How are you");
//	fr.close();
//--------------------------------------------------------------------------------------
//	Path p = Paths.get("../Hello2/om.txt");
//	Files.lines(p).forEach(System.out::println);
//--------------------------------------------------------------------------------------

//	File f = new File("../Hello2/om.txt");
//	Scanner sc = new Scanner(f);
//	while(sc.hasNextLine()) {
//		String line = sc.nextLine();
//		System.out.println(line);
//	}
//--------------------------------------------------------------------------------------

//	Path pa = Paths.get("../Hello2/om2.txt");
//	
//	List<String> li = List.of("Apple", "Banana", "Orange", "Kiwi", "Mango");
//	
//	Files.write(pa,  li);
	
		
//--------------------------------------------------------------------------------------
		
//		Path p = Paths.get("../Hello2/om.txt");
		
//		Files.lines(p).map(str->str.toLowerCase()).filter(str -> str.contains("a")).forEach(System.out::println);

	}

}
