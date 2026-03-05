import java.util.*;

public class GetIBite {
    public static int getIthBite(int num, int i){
        int bit = 1<<i;
         if((num & bit)==bit){
            return 1;
         }else{
            return 0;
         }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number ");
        int num = sc.nextInt();

        System.out.print("Enter the which bite you want ");
        int i = sc.nextInt();

        num = getIthBite(num,i);

        System.out.print("The "+i+" bite is "+num);
        sc.close();
    }
}
