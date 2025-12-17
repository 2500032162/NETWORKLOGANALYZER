package network;

import java.io.*;
import java.util.*;

public class LogReader {
	
	   public List<String> readLogs(String fileName) {
	        List<String> logs = new ArrayList<>();

	        try {
	            BufferedReader br = new BufferedReader(new FileReader(fileName));
	            String line;

	            while ((line = br.readLine()) != null) {
	                logs.add(line);
	            }
	            br.close();
	        } catch (Exception e) {
	            System.out.println("File Error: " + e.getMessage());
	        }

	        return logs;
	    }
	}
