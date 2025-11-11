import java.util.Scanner;

public class ex6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch;
        int i;
        ch="";
        System.out.println("entre the number of lines :8");
        i=sc.nextInt();
        while(
            i!=0
        ){
            ch=ch+"*";
            System.out.println(ch);
            i=i-1;
        }
    }
    
}
