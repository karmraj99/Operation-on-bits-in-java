import java.util.*;

public class SetIBite {
    public static int getIthBite(int num, int i){
        int bit = 1<<i;
        return (num | bit);
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number ");
        int num = sc.nextInt();

        System.out.print("Enter the which bite you want to change ");
        int i = sc.nextInt();

        num = getIthBite(num,i);

        System.out.print("Now the number is "+num);
        sc.close();
    }
}
