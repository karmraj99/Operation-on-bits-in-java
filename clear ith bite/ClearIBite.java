import java.util.*;

public class ClearIBite {
    public static int getIthBite(int num, int i){
        int bit = ~(1<<i);
         return (num & bit);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number ");
        int num = sc.nextInt();

        System.out.print("Enter the which bite you want to clear ");
        int i = sc.nextInt();

        num = getIthBite(num,i);

        System.out.print("The "+i+" bite is "+num);
        sc.close();
    }
}
