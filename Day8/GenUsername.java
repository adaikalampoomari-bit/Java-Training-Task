import java.util.Scanner;
import java.util.Random;
public class GenUsername{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter your name : ");
        String str;
        str=sc.nextLine();
        String[] name=str.split("@");
        Random rand=new Random();
        int randNum=rand.nextInt(100-1+1);
        String randString=String.valueOf(randNum);
        System.out.print("String Input"+str+"Random"+randNum+"Name"+name[0]+"String"+randString);
        String finalUsername=name[0].concat(randString);
        System.out.print("Final username: " + finalUsername);

    }
}