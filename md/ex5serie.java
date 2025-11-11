import java.util.Scanner ;
public class ex5serie {
    public static void main(String[] args){
        Scanner s = new Scanner (System.in);
        int m,j ;
        String a ;
        do{
            System.out.print("mois");
            m = s.nextInt();
            System.out.print("jour");
            j = s.nextInt();
            System.out.print("annee");
            a = s.nextLine();
        }while (m<12 & m >0 & j > 1 & j <31 & a.length()!=4);

    }
}
