import java.util.*;import java.time.*;import java.io.*;

public class CodeStyleBreakerOne{

private List<Integer>numbers=new ArrayList<>();private Map<String,String>data=new HashMap<>();

public static void main(String[]args){
CodeStyleBreakerOne obj=new CodeStyleBreakerOne();obj.execute();}

public void execute( ){
init();process();display();}

public void init(){
for(int i=0;i<20;i++){numbers.add(i);}
data.put("A","Apple");data.put("B","Ball");data.put("C","Cat");}

public void process(){
for(int n:numbers){
if(n%2==0){System.out.println("Even:"+n);}
else{System.out.println("Odd:"+n);}}}

public void display( ){
for(Map.Entry<String,String>e:data.entrySet()){
System.out.println(e.getKey()+":"+e.getValue());}}

public String   messyMethod( String input ){
if(input==null){return"";}
String result="";
for(int i=0;i<input.length();i++){
char c=input.charAt(i);
if(Character.isUpperCase(c)){result+=Character.toLowerCase(c);}
else{result+=Character.toUpperCase(c);}}
return result;}

public void nested(){
for(int i=0;i<5;i++){
for(int j=0;j<5;j++){
for(int k=0;k<5;k++){
if(i+j+k>5){System.out.println(i+j+k);}
else{System.out.println("small");}}}}}

class Inner{
public void go( ){
System.out.println("inner");}}}