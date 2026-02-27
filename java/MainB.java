import java.util.Scanner;
public class MainB
{
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 short n=sc.nextShort();
	 int res=0;
	 int a[]=new int [n];
	 for(int i =0;i<n;i++){
	      a[i]=sc.nextInt();
	      res+=a[i];
	      
	 }
	System.out.print(res);	
	}
}