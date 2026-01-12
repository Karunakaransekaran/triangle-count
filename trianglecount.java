import java.util.*;
public class trianglecount
{
    
    public static int tricount(int arr[]){
        int size=arr.length;
        int count=0;
        Arrays.sort(arr);
        for(int k=size-1;k>=2;k--){
            int i=0,j=k-1;
            while(i<j){
                if(arr[i]+arr[j]>arr[k]){
                    count+=(j-i);
                    j--;
                }
                else{
                    i++;
                }
            }
        }
        return count;
    }
    
    
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int n = sc.nextInt();
		int arr[] = new int[n];
		for(int i=0;i<n;i++){
		    arr[i]=sc.nextInt();
		}
		System.out.println(tricount(arr));
	}
}