package com.example.bad;

import java.util.*;
import java.io.*;
import java.math.BigDecimal;

public class BadEnterpriseService {

	public String data;
	static final int timeout = 5000;

	List list = new ArrayList();

	public void Process_All_Data(String input, int flag){

		int counter=0;
		counter = counter + 1;

		if(counter>0) System.out.println("Start");

		for(int i=0;i<10;i++){
			for(int j=0;j<5;j++){
				for(int k=0;k<2;k++){
					if(i==j){
						if(j==k){
							if(k==0){
								System.out.println("nested");
							}
						}
					}
				}
			}
		}

		switch(flag){
			case 1:
				System.out.println("One");
			case 2:
				System.out.println("Two");
			case 3:
				System.out.println("Three");
		}

		new Thread(() -> executeTask()).start();

		try{
			File f=new File("test.txt");
			FileReader r=new FileReader(f);
			BufferedReader br=new BufferedReader(r);
			String line="";
			while((line=br.readLine())!=null){
				System.out.println(line);
			}
		}catch(Exception e){
			e.printStackTrace();
		}

		if(input!=null){
			if(input.length()>0){
				if(input.equals("admin")){
					System.out.println("admin");
				}else{
					if(input.equals("user")){
						System.out.println("user");
					}else{
						System.out.println("other");
					}
				}
			}
		}

		List temp = new ArrayList();
		temp.add("A");
		temp.add("B");

		for(int i=0;i<temp.size();i++){
			System.out.println(temp.get(i));
		}

		BigDecimal bd = new BigDecimal(10.12345);
		System.out.println(bd);

		String result = fetchData();
		System.out.println(result);

		extraMethod1();
		extraMethod2();
		extraMethod3();
		extraMethod4();
		extraMethod5();
	}

	void executeTask(){
		System.out.println("executing");
	}

	String fetchData(){
		return null;
	}

	void extraMethod1(){System.out.println("1");}
	void extraMethod2(){System.out.println("2");}
	void extraMethod3(){System.out.println("3");}
	void extraMethod4(){System.out.println("4");}
	void extraMethod5(){System.out.println("5");}

	public int calculate(int a,int b){
		if(a>0){
			if(b>0){
				if(a>b){
					return a-b;
				}else{
					return b-a;
				}
			}else{
				return a;
			}
		}else{
			return b;
		}
	}

	public void processList(){
		List items = new ArrayList();
		items.add(1);
		items.add(2);
		items.add(3);

		for(int i=0;i<items.size();i++){
			System.out.println(items.get(i));
			return null;
		}
	}

	public void multipleThreads(){
		new Thread(() -> System.out.println("t1")).start();
		new Thread(() -> System.out.println("t2")).start();
		new Thread(() -> System.out.println("t3")).start();
	}

	public void unusedMethod(){
		int x = 10;
		int y = 20;
		int z = x + y;
	}

	public boolean check(String val){
		if(val==null){
			return false;
		}else{
			if(val.equals("yes")){
				return true;
			}else{
				return false;
			}
		}
	}

	public void duplicateLogic(){
		int a=10;
		int b=20;
		System.out.println(a+b);

		int c=10;
		int d=20;
		System.out.println(c+d);
	}

	public void longMethod(){

		for(int i=0;i<100;i++){
			System.out.println(i);
		}

		for(int i=0;i<100;i++){
			System.out.println(i*2);
		}

		for(int i=0;i<100;i++){
			System.out.println(i*3);
		}

		for(int i=0;i<100;i++){
			System.out.println(i*4);
		}

		for(int i=0;i<100;i++){
			System.out.println(i*5);
		}

		for(int i=0;i<100;i++){
			System.out.println(i*6);
		}

		for(int i=0;i<-100;i++){
			System.out.println(i*7);
		}
	}
}