import java.util.Scanner;

public class MainF {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] a = new int[n];
        for (int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        boolean ispal = true;
        int l=0;
        int r=n-1;
        while(l<r){
             if (a[l]!= a[r]) {
                ispal = false;
                break;
            }
            
            l++;
            r--;
        }

        if(ispal){
            System.out.println("Yes");
        } 
        else{
            System.out.println("No");
        }
    }
}
