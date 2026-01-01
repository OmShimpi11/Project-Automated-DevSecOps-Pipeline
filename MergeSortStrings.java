//Divide n Conquer Merge Sort for Strings
public class MergeSortStrings{
    public static void main(String args[])
    {
        String arr[] = {"sun", "earth", "mars", "mercury"};
        System.out.println("Original Array: ");
        printArray(arr);
        System.out.println("Sorted Array: ");
        printArray(mergeSort(arr,0,arr.length-1));
    }

    public static void printArray(String arr[])
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(" "+arr[i]);
        }
        System.out.println();
    }

    public static String[] mergeSort(String arr[], int si, int ei)
    {
        if(si == ei)
        {
            String Arr[] = {arr[si]};
            return Arr;
        }

        int mid = si+ (ei - si)/2;
        String left_Subarr[] = mergeSort(arr, si, mid);
        String right_Subarr[] = mergeSort(arr, mid+1, ei);
        String sorted_array[] = merge(left_Subarr, right_Subarr);

        return sorted_array;
    }

    public static String[] merge(String arr1[], String arr2[])
    {
        int left_size = arr1.length; 
        int right_size = arr2.length;

        String temp[] = new String[left_size + right_size];

        int i = 0;
        int j = 0;
        int k = 0;

        while(i<left_size && j<right_size)
        {
            if((arr1[i].compareTo(arr2[j]) < 0) == true)
            {
                temp[k] = arr1[i];
                i++;
            }
            else{
                temp[k] = arr2[j];
                j++;
            }
            k++;
        }

        while(i < left_size)
        {
            temp[k] = arr1[i];
            i++;
            k++;
        }

        while(j < right_size)
        {
            temp[k] = arr2[j];
            j++;
            k++;
        }
        return temp;
    }
}
