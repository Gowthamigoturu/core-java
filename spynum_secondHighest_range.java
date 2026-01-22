import java.util.Scanner;
class spynum_secondHighest_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int count=0;
        for(int i=n;i>=1;i--){
            int m=i;
            int sum=0;
            int prod=1;
            while(m>0){
                int r=m%10;
                sum=sum+r;
                prod=prod*r;
                m/=10;
            }
            if(sum==prod){
                count++;
                if(count==2){
                    System.out.println(i);
                }
            }
        }
    }
}