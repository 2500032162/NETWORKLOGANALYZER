package network;

import java.util.*;

public class LogAnalyzer {

	    public int countSuccess(List<String> logs) {
	        int count = 0;
	        for (String line : logs) {
	            if (line.contains("SUCCESS")) {
	                count++;
	            }
	        }
	        return count;
	    }

	    public int countFailed(List<String> logs) {
	        int count = 0;
	        for (String line : logs) {
	            if (line.contains("FAILED")) {
	                count++;
	            }
	        }
	        return count;
	    }

	    // NEW METHOD: Count IP addresses
	    public void countIPAddresses(List<String> logs) {
	        Map<String, Integer> ipCount = new HashMap<>();

	        for (String line : logs) {
	            String[] parts = line.split(" ");
	            String ip = parts[0];   // first word is IP address

	            ipCount.put(ip, ipCount.getOrDefault(ip, 0) + 1);
	        }

	        System.out.println("\nIP Address Count:");
	        for (String ip : ipCount.keySet()) {
	            System.out.println(ip + " -> " + ipCount.get(ip));
	        }
	    }
	}
