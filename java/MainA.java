import java.util.Scanner;
public class MainA
{
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 short n=sc.nextShort();
	 int a[]=new int [n];
	 for(int i =0;i<n;i++){
	      a[i]=sc.nextInt();
	      System.out.print(a[i]+" ");
	 }
		
	}
}