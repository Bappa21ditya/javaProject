package com.security.java_project.binary_search;

public class binary_search {


    public static int findMinElement(int nums[])
    {
        int i=0;
        int j= nums.length-1;

        while(i<=j)
        {
            int mid = i + (j - i) / 2;

            // Current search space is already sorted
            if(nums[i]<nums[j])
            {
                return nums[i];
            }
            // Minimum is in the left half (including mid)
            else if(nums[mid]<nums[j])
            {
                j=mid;
            }
             else
            {
                i=mid+1;
            }

           }
        return nums[i];
    }

    public  static boolean  bs(int nums[],int k)
    {
          int i=0;
          int j= nums.length-1;

         while(i<=j)
         {
             int mid = i + (j - i) / 2;
             if(nums[mid]==k)
             {
                 return true;
             }
             else if(nums[mid]<k)
             {
                 i=mid+1;
             }
             else
             {
                 j=mid-1;
             }


         }

        return false;

    }


    public static void main(String[] args)
    {
        int nums[]={1,2,3,4,5,60};
        int arr[]={10,12,0,1,2,3,5,7};
        int k=30;
        System.out.println(bs(nums,k));
        System.out.println(findMinElement(arr));


    }
}
