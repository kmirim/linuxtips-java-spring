package linuxtips.demo.day10;
import java.util.Arrays;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        int arrayOrdenado[] = nums.clone();
        Arrays.sort(arrayOrdenado);
        
        //primeira verificacao se primeiro numero é maior que a soma, entao para
        //se os dois maiores numeros sao menos que target, entao para
        int first = arrayOrdenado[0];
        int end = arrayOrdenado[nums.length - 1];
        if (first >= target || end + arrayOrdenado[nums.length - 2] < target)
            return new int[]{};
        
        int left = 0;
        int right = nums.length - 1;
        while (left < right)
        {
            int sum = arrayOrdenado[left] + arrayOrdenado[right];
            if(sum == target)
                return index(nums, arrayOrdenado[left], arrayOrdenado[right]);
            else if (sum < target)
                left++;
            else 
                right--;
        }
        return new int[]{};
    }
    public int[] index (int nums[], int i, int j){
        int retLeft = -1;
        int retRight = -1;
        int k = 0;
        while(k < nums.length)
        {
            if(nums[k] == i && retLeft == -1)
                retLeft = k;
            else if(nums[k] == j && retRight == -1)
                retRight = k;
            k++;
        }
        return new int []{retLeft, retRight};
    }
    public static void main(String[] args)
    {
        int arr[] = {1, 2, 20, -1 ,5};
        int t = 19;

        Solution solution = new Solution();
        int ret[] = solution.twoSum(arr, t);
        
        System.out.println(Arrays.toString(ret));
    }
}
