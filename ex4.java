import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String ch;
        int y,x;
        y=1;
        ch="";
        do{
            System.out.println("donner");
            x=sc.nextInt();
        }
        while(
            x<0
        );
        if(x==0){
            System.out.println("0! =1");
        }
        else{
            while(x>1){
                y=y*x;
                ch=ch+x+"*";
                x=x-1;
            }
        }
        ch=ch+"1";
        System.out.println(ch+"="+y);
        
    }
}
