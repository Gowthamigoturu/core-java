import java.util.Scanner;
class SecondHighest_prime_range{
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int count=0;
        int j=n;
        while(j>=2){
            boolean a=true;
            for(int i=2;i<=j/2;i++){
                if(j%i==0)
                {
                    a=false;
                    break;
                }
            }
            if(a){
                count++;
                if(count==2){
                    System.out.print(j+" ");
                    break;
                }
            }
            j--;
        }
    }
}