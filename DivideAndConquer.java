

public class DivideAndConquer {

    public static void printArray(String arr[]){
   for(int i=0;i<arr.length;i++){
    System.out.print(arr[i]+" ");
   }
    }
    //merge sort technique
    public static void mergeSort(int arr[],int si,int ei){
        if(si>=ei){
            return;
        }
        int mid=si+(ei-si)/2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);
        merge(arr, mid, si, ei);
    }
    public static void merge(int arr[],int mid,int si,int ei){
        int temp[]=new int[(ei-si)+1];
      int i=si;
      int j=mid+1;
      int k=0;
      while(i<=mid && j<=ei){
        if(arr[i]<arr[j]){
        temp[k]=arr[i];
        i++;
        }else{
            temp[k]=arr[j];
            j++;
        }
        k++;
      }
      //left part
      while(i<=mid){
        temp[k++]=arr[i++];
      }
      //right part
      while(j<=ei){
        temp[k++]=arr[j++];
      }
      for (k=0,i=si;k<temp.length;k++,i++) {
        arr[i]=temp[k];  
      }
    
    }


    
//quicksort
public static void quicksort(int arr[],int si,int ei){

  if(si>=ei){
    return;
  }
      int pivotIndex=partition(arr, si, ei);
      
      quicksort(arr, si, pivotIndex-1); //for left part
      quicksort(arr, pivotIndex+1,ei); //for right part
  
}
public static int partition(int arr[],int si,int ei){
    int pivot=arr[ei];
    int i=si-1;
    for(int j=si;j<ei;j++){
        if(arr[j]<=pivot){
            i++;
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
        }

    }
              i++;
            int temp=pivot;
            arr[ei]=arr[i];
            arr[i]=temp;
            return i;

}


// search in rotated sorted array
public static int searchRotated(int arr[],int tar, int si, int ei){
    if(si>ei){
        return -1;
    }
    int mid = si+(ei-si)/2;

    if(arr[mid]==tar){
        return mid;
    }

    // mid lie on L1
    if(arr[si]<=arr[mid]){
        // case a
        if(arr[si]<=tar && tar<=arr[mid]){
            return searchRotated(arr, tar, si, mid-1);
        }else{
            return searchRotated(arr, tar, mid+1, ei);
        }

    }else{
        if(tar>arr[mid] && tar<=arr[ei]){
            return searchRotated(arr, tar, mid+1, ei);
        }else{
            return searchRotated(arr, tar, si, mid-1);
        }

    }
}


//assignment questions
public static void mergeString(String arr[],int si,int ei){
    if(si>=ei){
        return;
    }
    int mid=si+(ei-si)/2;
    mergeString(arr, si, mid);
    mergeString(arr, mid+1, ei);
    compareString(arr, mid, si, ei);
}
public static void compareString(String arr[],int mid,int si,int ei){
     String temp[]=new String[ei-si+1];
     int i=si;
     int j=mid+1;
     int k=0;
     while(i<=mid && j<=ei){
        if(arr[i].compareTo(arr[j])<0){
      temp[k]=arr[i];
      i++;
        }else{
            temp[k]=arr[j];
            j++;
        }
        k++;
     }
     while(i<=mid){
        temp[k++]=arr[i++];
     }
     while(j<=ei){
        temp[k++]=arr[j++];
     }
     for(i=si,k=0;k<temp.length;i++,k++){
        arr[i]=temp[k];
     }

}



//find majority element
public static void majorityEle(int arr[]){
    
}
    public static void main(String[] args) {
        // int arr[]={4,5,6,7,0,1,2};
        String arr[]={"sun","earth","mars","mercury"};
        // mergeSort(arr, 0, arr.length-1);
        // printArray(arr);
        // quicksort(arr, 0, arr.length-1);
        // printArray(arr);
        // System.out.println(searchRotated(arr, 0, 0, arr.length-1));
        mergeString(arr, 0, arr.length-1);
        printArray(arr);

        
    }
}
 