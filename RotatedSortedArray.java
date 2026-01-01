//Rotated Array Search using Divide n Conquer approach
public class RotatedSortedArray {
    public static void main(String args[])
    {
        int arr[] = {22,44,66,88,11,12,13,14};
        int target = 88;
        int target_index = search(arr, target, 0, arr.length-1);
        System.out.println(target_index);
    }
    public static int search(int arr[], int target, int si, int ei)
    {
        if(si > ei)
        {
            return -1;
        }

        int mid = si+ (ei-si)/2;

        if(arr[mid] == target)
        {
            return mid;
        }
        //mid on line 1
        if(arr[si] <= arr[mid])
        {
            if(arr[si] <= target && target <= arr[mid])
            {
                return search(arr, target, si, mid-1);
            }
            else{
                return search(arr, target, mid+1, ei);
            }
        }
        //mid on line 2
        else{
            if(arr[mid] <= target && target <= arr[ei])
            {
                return search(arr, target, mid+1, ei);
            }
            else{
                return search(arr, target, si, mid-1);
            }
        }
    }
}
