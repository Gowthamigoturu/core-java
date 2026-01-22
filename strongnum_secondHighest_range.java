import java.util.Scanner;
class strongnum_secondHighest_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int count=0;
        for(int i=n;i>=1;i--){
            int sum=0;
            int m=i;
            while(m>0){
                int d=m%10;
                int prod=1;
                for(int j=1;j<=d;j++){
                    prod*=j;
                }
                sum+=prod;
                m/=10;
            }
            if(sum==i){
                count++;
                if(count==2){
                    System.out.println(i);
                }
            }
        }
    }
}