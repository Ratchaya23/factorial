import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		System.out.println("Enter n value");
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int temp=n;
		int sum=0;
		while(n>0){
		    int digit=n%10;
		int fact=1;
		for(int i=1;i<=digit;i++){
		    fact=fact*i;
		}
		sum=sum+fact;
		n=n/10;
		}
		if(sum==temp){
		System.out.println("strong number");
		}
		else{
		    System.out.println("not a strong number");
		}
		}
}