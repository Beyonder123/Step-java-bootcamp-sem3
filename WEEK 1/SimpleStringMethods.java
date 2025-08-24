
public class SimpleStringMethods{
public static void main(String[] args){
String text = "Welcome to java";
System.out.println("Lenght: "+ text.length());
System.out.println("First 'a' at index: "+ text.indexOf('a'));

System.out.println("Sunstring(0,7): "+ text.substring(0,7)+ "'");

System.out.println("Trimmed: "+ text.trim() + "'" );

System.out.println("Upppercase: "+ text.toUpperCase());

String other = "welcome to java";
System.out.println("Equals Ignore Case: "+ text.trim().equalsIgnoreCase(other));

}
}