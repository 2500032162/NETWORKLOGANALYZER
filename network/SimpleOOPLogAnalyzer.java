package network;

import java.util.*;

public class SimpleOOPLogAnalyzer {
	
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter log file name: ");
	        String fileName = sc.nextLine();

	        LogReader reader = new LogReader();
	        List<String> logs = reader.readLogs(fileName);

	        LogAnalyzer analyzer = new LogAnalyzer();

	        int success = analyzer.countSuccess(logs);
	        int failed = analyzer.countFailed(logs);

	        System.out.println("\n----- LOG ANALYSIS REPORT -----");
	        System.out.println("Total Log Lines: " + logs.size());
	        System.out.println("Successful Logins: " + success);
	        System.out.println("Failed Logins: " + failed);

	        // IP Address Analysis
	        analyzer.countIPAddresses(logs);

	        sc.close();
	    }
	}

