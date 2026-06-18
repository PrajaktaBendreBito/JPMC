package com.example.bad;

import java.util.*;

class helper {

	void doStuff(){
		System.out.println("stuff");
	}
}

class BadUtils {

	void methodOne(){System.out.println("One");}
	void methodTwo(){System.out.println("Two");}

	void loop(){
		List list = new ArrayList();
		for(int i=0;i<list.size();i++){
			System.out.println(list.get(i));
		}
	}
}