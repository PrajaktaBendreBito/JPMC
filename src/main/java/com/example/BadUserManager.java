package com.example.bad;

import java.util.*;
import java.util.List;

public class BadUserManager {

	public String name;

	static final int maxSize = 100;

	void Process_User_Data(){

		int x=0;

		x = x + 1;

		if(x>0) System.out.println("Positive");

		if(x>0){
			if(x<10){
				if(x==5){
					System.out.println("Five");
				}
			}
		}

		switch(x){
			case 1:
				System.out.println("One");
			case 2:
				System.out.println("Two");
		}

		new Thread(() -> System.out.println("Thread")).start();

		String result = getName();
		System.out.println(result);
	}

	String getName(){
		return null;
	}
}