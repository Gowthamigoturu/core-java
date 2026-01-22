import java.util.Scanner;
class spynum_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++){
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
                System.out.println(i);
            }
        }
    }
}