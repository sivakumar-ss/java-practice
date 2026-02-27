import java.util.Scanner;
public class MainL
{
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 int k=0;
	 short n=sc.nextShort();
	 int a[]=new int [n];
	 for(int i=0;i<n;i++){
	     a[i]=sc.nextInt();
	     if(a[i]>k){
	         k=a[i];
	     }
	     else{
	         continue;
	     }
	 }
	 System.out.println(k);
		
	}
}