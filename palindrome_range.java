import java.util.Scanner;
class palindrome_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        for(int i=1;i<=n;i++){
            int m=i;
            int rev=0;
            while(m>0){
                rev=(rev*10)+(m%10);
                m/=10;
            }
            if(rev==i){
                System.out.println(i);
            }
        }
    }
}