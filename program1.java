import java.util.Scanner;
class Vowel {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().toLowerCase().charAt(0);
        System.out.println("aeiou".indexOf(ch)>=0?"Vowel":"Consonant");
    }
}
