import java.util.Scanner;

public class app3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch,chr,b;
        int i;
        do { 
             System.out.println("donner une chaine ");
            b=sc.nextLine();
            
        } while (b.length()>20);
        b=b.toLowerCase();
        for (i=0;i<b.length();i++) {
            if(i==0 || b.charAt(i-1)==""){
                b.oppend()

            }
            
        }
        
    }
}
