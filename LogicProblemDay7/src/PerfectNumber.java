import java.util.*;
public class PerfectNumber {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("Enter the number:");
        int num=sc.nextInt();

        int sum=0;

        for(int i=1;i<num;i++){
            if(num%i==0){
                sum+=i;
                System.out.print(i + " ");

            }

        }
        System.out.println("\nsum:"+sum);
        if(sum==num){
            System.out.print("perfect number");
        }else{
            System.out.print("not a perfect number");
        }

    }
}
