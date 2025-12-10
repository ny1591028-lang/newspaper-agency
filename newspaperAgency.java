
import java.util.Scanner;

public class newspaperAgency {
    public static void main(String[] args) {
        System.out.println("Welcome to Newspaper Agency");
        Scanner sc = new Scanner(System.in);
        int c=sc.nextInt();
        int pse=sc.nextInt();
        int psp=sc.nextInt();
        int se=c*pse;
        int sp=c*psp;
        System.out.printf("Total selling of English newspapers:Rs.%d\n",se);
        System.out.printf("Total cost of English  newspapers:Rs.%d\n",sp);
        System.out.printf("after aloins and spending: Rs.%d\n",se-sp-100);
    }
    
}
