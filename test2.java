
import java.util.Scanner;

public class test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ch=sc.nextLine();
        String ch2="";
        for (int i = 0; i < ch.length(); i++) {
            ch2=ch.charAt(i)+ch2;
        }System.out.println(ch);
        System.out.println(ch2);
        if (ch.equals(ch2)) {
            System.out.println("palindrome");
            
        }else{
            System.out.println("non palindrome");
        }


    }
    
}
