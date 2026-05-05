import java.util.*;
public class problem2 {
    public static int transform(int n, int k, int[] arr){
        boolean flag = false;
        int sum=arr[0];
        Arrays.sort(arr);
        for (int i = 1; i < n; i++) {
            sum+=arr[i];
            if((arr[i]-arr[i-1]) % k == 0) continue;
            else flag=true;
        }
        if(flag==true) return -1; //if diff bw elements is not multiple of k
        int avg=sum/n;
        //bs
        int lo=0, hi=n-1;
        int lb = n; //lowerbound
        while(lo<=hi){
            int mid = lo+(hi-lo)/2;
            if(arr[mid]>=avg){
                lb=Math.min(lb,mid);
                hi=mid-1;
            }
            else lo=mid+1;
        }
        int ele = arr[lb]; //reqd element
        int count =0; //min total no of operations required
        for (int i = 0; i < n; i++) {
            int diff=0;
            if(arr[i]<ele){
                diff=ele-arr[i];
                count+=diff/k;
            }
            else if(arr[i]>ele){
                diff=arr[i]-ele;
                count+=diff/k;
            }
            else continue;
        }
        return count;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter elements of array : ");
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.print("Enter k : ");
        int k = sc.nextInt();
        System.out.print("Minimum number of operations required : "+transform(n,k,arr));
    }
}
