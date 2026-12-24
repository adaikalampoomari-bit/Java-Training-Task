import java.util.Scanner;
public class StringOperation{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String str ="Welcome";
        //System.out.print(str);
        System.out.println(str.toLowerCase());
        System.out.println(str.toUpperCase());
        System.out.println(str.length());
        System.out.println(str.trim());
        System.out.println(str.substring(5));
    }
}