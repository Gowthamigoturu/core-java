import java.util.Scanner;
class prime_alternative_range {
    public static void main(String[] args) {
        System.out.println("Enter a num:");
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        int j=2;
        int count=0;
        while(j<=n){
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
                if(count%2!=0){
                    System.out.print(j+" ");
                    
                }
                
            }
            j++;
        }
    }
}