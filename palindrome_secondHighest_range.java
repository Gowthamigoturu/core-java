import java.util.Scanner;
class palindrome_secondHighest_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int count=0;
        for(int i=n;i>=1;i--){
            int m=i;
            int rev=0;
            while(m>0){
                rev=(rev*10)+(m%10);
                m/=10;
            }
            if(rev==i){
                count++;
                if(count==2){
                    System.out.println(i);
                }
            }
        }
    }
}