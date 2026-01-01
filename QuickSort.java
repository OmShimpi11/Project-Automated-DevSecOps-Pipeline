//Divide n Conquer
public class QuickSort {
    public static void main(String args[])
    {
        int arr[] = {2,5,1,99,22,1};
        printArray(arr);
        quickSort(arr,0,arr.length-1);
        printArray(arr);
    }

    public static void printArray(int arr[])
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(" "+arr[i]);
        }
        System.out.println();
    }

    public static void quickSort(int arr[], int si, int ei)
    {
        if(si >= ei)
        {
            return;
        }

        int pi = partition(arr, si, ei);
        quickSort(arr, si, pi - 1);
        quickSort(arr, pi + 1, ei);
    }

    public static int partition(int arr[], int si, int ei)
    {
        int pivot = arr[ei];
        int i = si-1;

        for(int j=si; j<ei; j++)
        {
            if(arr[j] <= pivot)
            {
                i++;
                //swap
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp; 
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;    
        
        return i;
    }
}
