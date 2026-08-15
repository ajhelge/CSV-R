package org.openjfx.csv_r;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

import com.opencsv.CSVReader;

class State{
	
	private static List<String[]> data = new ArrayList<>();
	private static List<String> fields = new ArrayList<>();
	
	/**
	 * A method to import data from files into the application's
	 * working memory.
	 * @param f
	 */
	public static void importDataFromFile(File f) {
    	try {
    		FileReader fileReader = new FileReader(f);
    		String fileExtension = getFileExtension(f.getName());
    		System.out.println("NOTIFICATION: file extension of input file = " + fileExtension);
    		
    		switch(fileExtension) {
	    		case ".csv":
	    			CSVReader csvReader = new CSVReader(fileReader);
	    			// Initialize Fields
	    			String[] line = csvReader.readNext();
	    			for(String str : line) {
	    				fields.add(str);
	    			}
	    			// Initialize data.
	    			line = csvReader.readNext();
	    			while(line != null) {
	    				data.add(line);
	    				line = csvReader.readNext();
	    			}
	        		csvReader.close();
	    		//case ".xlxs": Add more cases to support more file types.
    		}
    		
    	}catch(FileNotFoundException e) {
    		e.printStackTrace();
    	}catch(IOException e) {
    		e.printStackTrace();
    	}
	}

	public State() {
		
	}
	
	public List<String[]> getAllData() {
		return State.data;
	}
	
	public List<String> getAllFields() {
		return State.fields;
	}
	
	private static String getFileExtension(String filename) {
		Pattern pattern = Pattern.compile("\\.([^.]+)$"); // Regex to find file extension.
		Matcher matcher = pattern.matcher(filename);
		matcher.find();
		return matcher.group();
	}

}