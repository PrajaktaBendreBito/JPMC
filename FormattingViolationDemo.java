import java.util.*;import java.io.*;

public class FormattingViolationDemo{

private   List<String>items=new ArrayList<>();  private Map<String,Integer>map=new HashMap<>();

public static void main(String[]args){
FormattingViolationDemo obj=new FormattingViolationDemo();
obj.run();}

public void run( ){
for(int i=0;i<10;i++){items.add("Item"+i);}

if(items.size()>5){
System.out.println("More than 5 items");}
else
{System.out.println("Less or equal to 5");}

processItems(); printMap( );

try{
readFile("test.txt");}catch(Exception e){System.out.println("Error:"+e.getMessage());}

}

public void processItems(){
for(String s:items){
if(s.length()>4){System.out.println(  s.toUpperCase() );}
else{System.out.println(s.toLowerCase());}}}

public void printMap( ){
for(int i=0;i<items.size();i++){
map.put(items.get(i),i);}

for(Map.Entry<String,Integer>entry:map.entrySet()){
System.out.println(entry.getKey()+" -> "+entry.getValue());}}

public void readFile(String file){
BufferedReader br=null;
try{
br=new BufferedReader(new FileReader(file));
String line=null;
while((line=br.readLine())!=null){
if(line.trim().isEmpty())
{continue;}
System.out.println(line);}}
catch(IOException e){
System.out.println("IO Error");}
finally{
try{
if(br!=null){br.close();}}
catch(IOException e){System.out.println("Close Error");}}}

public int  calculate(int a,int b){
if(a>b){return a-b;}
else if(a<b){return b-a;}
else{return 0;}}

public void complexLogic(){
int x=10;int y=20;int z=30;

if(x<y&&y<z){
for(int i=0;i<5;i++){
for(int j=0;j<5;j++){
if(i%2==0){System.out.println("Even:"+i+j);}
else{System.out.println("Odd:"+i+j);}}}}
else{System.out.println("Condition failed");}

switch(x){
case 1:{System.out.println("One");break;}
case 10:{System.out.println("Ten");break;}
default:{System.out.println("Other");}}}

class InnerClass{
public void doInner( ){
System.out.println("Inner");}}}