import java.util.Arrays;

public class Sorting {


//bubble sort
    public static void bubblesort(int arr[]){
    for(int turn=0;turn<arr.length-1;turn++){
        int swap=0;
        for(int j=0;j<arr.length-1-turn;j++){
            if(arr[j]>arr[j+1]){
                
                int temp=arr[j];
                arr[j]=arr[j+1];
                arr[j+1]=temp;
                swap+=1;
            }
        }
        if(swap==0){
            System.out.println("array is already sorted :"+ (turn+1));
            break;
        }
    }
}

//selection sort

public static void SelectionSort(int arr[]){
  for(int i=0;i<arr.length-1;i++){
    int minPos=i;
    for(int j=i+1;j<=arr.length-1;j++){
        if(arr[minPos]>arr[j]){
            minPos=j;
        }
    }
    int temp=arr[minPos];
    arr[minPos]=arr[i];
    arr[i]=temp;
  }
} 

//insertion sort
public static void InsertionSort(int arr[]){
    for(int i=1;i<arr.length;i++){
        int curr=arr[i];
        int prev=i-1;
        while(prev>=0 && arr[prev]>curr){
        
            arr[prev+1]=arr[prev];
            prev--;
        }
        arr[prev+1]=curr;

    }
}
//counting sort
public static void countingSort(int arr[]){
    int max=Integer.MIN_VALUE;
    for(int i=0;i<arr.length;i++){
        max=Math.max(max,arr[i]);
    }
    int count[]=new int[max+1];
    for(int i=0;i<arr.length;i++){
        count[arr[i]]++;
    }
    //sort
    int j=0;
    for(int i=0;i<count.length;i++){
        while(count[i]>0){
        arr[j]=i;
        j++;
        count[i]--;
        }
    }
}







    public static void printarr(int arr[]){
        for(int i=0;i<arr.length;i++){
          System.out.print(arr[i]+" ");
        }
       
    }


public static void main(String[] args) {
    int arr[] ={1,4,1,3,2,4,3,7};
        System.out.println("Original Array:");
        printarr(arr);

        // bubblesort(arr);
        // SelectionSort(arr);
        // InsertionSort(arr);
        Arrays.sort(arr,0,3);
        // for reverse order
        // Arrays.sort(arr,Collections.reverseOrder());
        // Arrays.sort(arr,0,3,Collections.reverseOrder());
        countingSort(arr);


        System.out.println("Sorted Array:");
        printarr(arr);
}

}
