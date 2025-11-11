import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("donner un eniter de 1 a 12");
         int a ;
         do{
            a=sc.nextInt();
         }
         while(a<0);
         switch (a) {
            case 12,1,2:
                   System.out.println("niver");
                   break;
            case 3,4,5:
                System.out.println("printemps");
                break;
            case 6,7,8:
            System.out.println("ete");
            break;
            case 9,10,11:
            System.out.println("autome");
            default:
                break;

         }
    }
    
}
