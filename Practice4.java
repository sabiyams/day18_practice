import java.util.*;
public class Practice4 {
	public static int[] checkTwoSum(int[] arr,int target) {
		int left=1;
		int right=arr.length-1;
		while(left<right) {
			int sum=arr[left]+arr[right];
			if(sum==target) {
				return new int[] {arr[left],arr[right]};
			}else if(sum>target) {
				right--;
			}else {
				left++;
			}
		}
		return new int[] {-1,-1};
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int[] arr=new int[5];
		for(int i=0;i<5;i++) {
			arr[i]=sc.nextInt();
		}
		int target=sc.nextInt();
		int[] res=checkTwoSum(arr,target);
		System.out.println("[" + res[1] + "," +  res[2] + "]");
		sc.close();
	}

}
