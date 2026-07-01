package Array;
import java.util.*;
public class TwoSum1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array: ");
        int arrlen = sc.nextInt();
        int[] arr = new int[arrlen];
        for(int i = 0; i <arrlen; i++){
            System.out.println("enter element at: " +i +" index  :  ");
            arr[i]=sc.nextInt();
        }

        //  for(int i = 0; i <arrlen; i++){
        //     System.out.println("element at: " +i +"is :  " + arr[i]);
            
        // }

        System.out.println("the number you want from array: ");
        int target = sc.nextInt();
         for(int i=0;i<arrlen-1; i++){
            for(int j= i+1; j<arrlen; j++){
                if(arr[i]+arr[j] == target){
                    System.out.println("index to be added are : " +i +"and "+ j);
                    break;
                }
            }
         }

    }
}


class Solution {
    public int[] twoSum(int[] nums, int target) {
         for(int i=0;i<nums.length-1; i++){
            for(int j= i+1; j<nums.length; j++){
                if(nums[i]+nums[j] == target){
                return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }
}