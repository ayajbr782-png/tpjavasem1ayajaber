import java.util.Scanner;

public class actv4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("entrer un nombre entiers : ");
        int n = sc.nextInt();
        int somme =0;
        for(int i=1;i<=n;i++){
            somme =somme +i;
        }
        System.out.println("la somme des entiers  de 1 a"+n+"est"+somme);
        sc.close();

    }
    
}
