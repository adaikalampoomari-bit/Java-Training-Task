import java.util.Scanner;
public class CheckExist{
    public static void main(String[] args){
        String str;
        char ch;
        System.out.println("Enter your word : ");
        Scanner sc = new Scanner(System.in);
        str = sc.nextLine();
        ch = sc.next().charAt(0);
        for(int i = 0; i<str.length(); i++){
            if(str.charAt(i)==ch){
                System.out.println("Found");
            }
            else{
                System.out.println("Not Found");
            }
        }             

    }
}