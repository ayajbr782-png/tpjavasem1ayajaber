import java.util.Scanner;

public class ex3 {
   public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int a,i;
    do{
         System.out.println("entrez un nombres compris entre 1 et 10");
         a=sc.nextInt();
    }
    while(a>10 & a<1 );
    for(i=1 ; i<11 ; i++){
        System.out.println(a+"*"+i+"="+i*a);

    }
   }
    
}
