package com.srm.jav;

public class javac {

	    public static void main(String[] args) {
	        if (args.length == 0) {
	            System.out.println("Hello, World!");
	        } else {
	            String result = "Hello, ";

	            for (String name : args) {
	                result += name + ", ";
	            }

	            // Remove trailing ", "
	            result = result.substring(0, result.length() - 2);

	            result += "!";
	            System.out.println(result);
	        }
	    }
	}

