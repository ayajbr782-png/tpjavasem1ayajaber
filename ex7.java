import java.util.Scanner;
public class ex7 { 
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x;
        do { 
            System.out.println("saisir une nombre");
            x=sc.nextInt();
        } while (x==0);
        if (x%2==0) {
            System.out.println("le nombre est paire");
            
        }else{
            System.out.println("le nombre est impaire");
        }
        
    }
    
}
