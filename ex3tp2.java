import java.util.StringTokenizer;

public class ex3tp2 {
    public static void main(String[] args) {
        String texte1="bonjour les etudients , bienvenue en javal";
        StringTokenizer st1=new StringTokenizer(texte1);
        System.out.println("decoupage les textes en mots");
        while (st1.hasMoreElements()) {
            System.out.println(st1.nextToken());
            
            
        }
        System.out.println("le texte principale est : "+texte1);
    }
    
}
