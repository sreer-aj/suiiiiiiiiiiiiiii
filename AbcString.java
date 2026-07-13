import java.util.*;
import java.lang.*;
public class AbcString
{
public static void main (String arg[])
{
String Str1 ="hel";
String Str2 ="java";
String result=Str1.concat(Str2);
System.out.println("Concatenation:"+result);
String sub = Str1.subString(1,4);
System.out.println("SubString:"+sub);
int value = Str1.compareto(Str2);
if(value==0)
System.out.println("Str1 is greater than S2");
else
System.out.println("Str1 is less than S2");
}
}
