import java.util.Scanner;
import java.lang.Math;
class armstrong_alternative_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int countalt=0;
        int n=s.nextInt();
        for(int i=1;i<=n;i++){
            int count=0;
            int m=i;
            int temp=i;
            while(temp>0){
                count++;
                temp/=10;
            }
            int sum=0;
            temp=i;
            while(temp>0){
                int d=temp%10;
                sum=sum+(int)Math.pow(d,count);
                temp/=10;
            }
            if(sum==m){
                countalt++;
                if(countalt%2!=0){
                    System.out.println(m);
                }
            }
        }
    }
}