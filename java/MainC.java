import java.util.Scanner;
public class MainC
{
	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 short n=sc.nextShort();
	 int a[]=new int [n];
	 for(int i =0;i<n;i++){
	      a[i]=sc.nextInt();
	 }
	 short b=sc.nextShort();
	 for(int i=0;i<n;i++){
	 if(a[i]==b){
	     System.out.println("Yes");
	 }
	 else{
	     System.out.println("No");
	 }
	 }
	}
}