import java.util.Scanner;

public class MainD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); 
        int[] a = new int[n];
        int k = 0;
        int j = 0;
        for (int i=0;i<n;i++){
            a[i]=sc.nextInt();
            if (a[i]>k) {
                k = a[i];
                j = i;
            }
        }

        System.out.println(j);
    }
}
