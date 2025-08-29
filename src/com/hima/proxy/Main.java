package com.hima.proxy;

import java.util.Arrays;
import java.util.List;

public class Main {
public static void main(String[] args) {
	 List<String> sites= Arrays.asList("test1","test2","twitter","youtube","facebook");
	InternetServiceProvider isp = new InternetProxy();
	
	for(String s :sites) {
		System.out.println(isp.serveSite(s));
	}
}
}
