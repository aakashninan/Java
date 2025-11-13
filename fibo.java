import java.util.Scanner;
class fibo{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the number of terms in the seres");
        int n=s.nextInt();
        int first=0;
        int sec=1;
        System.out.print("0 1");
        for(int i=3;i<=n;i++){
            int next=first+sec;
            System.out.println(" "+next);
            first=sec;
            sec=next;
        }
    }
}