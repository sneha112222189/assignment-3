import java.util.*;

class Main {
    //main function
    public static void main(String[] args) {
        int[] nums = {1, 1, 2};
        List<List<Integer>> li = new ArrayList<>();
        permutations(nums,0,li);
        System.out.println(li);
    }
    //function to permute the array
    static void permutations(int[] nums,int i,List<List<Integer>> li){
        //base case
        if(i==nums.length){
            List<Integer> temp = new ArrayList<>();
            for (int n : nums) temp.add(n);
            li.add(temp);
            return;
        }
        //hashset to avoid duplicates
        Set<Integer> s = new HashSet<>();
        
        for(int j=i;j<nums.length;j++){
            if(s.contains(nums[j])) continue;
            s.add(nums[j]);

            swap(nums,i,j); //swapping th elements for possible permutation
            permutations(nums,i+1,li); //recursive call
            swap(nums,i,j); //backtrack
        }
        
    }

    //function to swap two elements in the array
    static void swap(int[] nums,int x,int y){
        int temp = nums[x];
        nums[x]=nums[y];
        nums[y]=temp;
    }
}
