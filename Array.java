
import java.util.*;

public class Array{

    public static int linearsearch(String menu[],String key){
        for(int i=0;i<menu.length;i++){
            if(menu[i]==key){
                return i;
            }
        }
        return -1;
    }

   public static int largestnumber(int marks[]){
    int num=Integer.MIN_VALUE;
    for(int i=0;i<marks.length;i++){
        if(marks[i]>num){
            num=marks[i];
        }
    }
    return num;
   }

   public static int binarySearch(int marks[],int key){
    int start=0;
    int end=marks.length-1;
    while (start<=end) {
        int mid = (start+end)/2;
        if(marks[mid]==key){
            return mid;
        } else if (marks[mid]>key) {
            end=mid-1;
            
        }else if(marks[mid]<key){
            start = mid+1;
        } 
    }
    return -1;
   }

   public static void reverseArray(int marks[]){
    int first = 0;
    int last = marks.length-1;

    while(first<last){
         int temp = marks[first];
        marks[first] = marks[last];
        marks[last] = temp;

        first++;
        last--;
    }

   }

   public static void pair(int marks[]){
    for(int i=0;i<=marks.length-1;i++){
        for(int j=i+1;j<=marks.length-1;j++){
            System.out.print("("+marks[i]+","+marks[j]+")");
        }
        System.out.println();
    }
   }

   public static void Subarray(int marks[]){
    int ts=0;
    int largest = Integer.MIN_VALUE;
    int smallest = Integer.MAX_VALUE;
    int prefix[]=new int[marks.length];

    prefix[0]=marks[0];
    for(int i=1;i<prefix.length;i++){
        prefix[i]=prefix[i-1]+marks[i];
    }
    
    for(int i=0;i<=marks.length-1;i++){
        int start=i;
        for(int j=i;j<=marks.length-1;j++){
            int end=j;
             int currsum=start==0?prefix[end]:prefix[end]-prefix[start-1];
            // for(int k=i;k<=j;k++){
               
            // System.out.print(marks[k]+" ");
            //   sum+=marks[k];
            // }
            System.out.println();
            System.out.println("sum of subarray="+currsum);
            if(largest<currsum){
                largest=currsum;
            }
            if(smallest>currsum){
                smallest=currsum;
            }
             ts++;
           
        }
        System.out.println();
    }

    System.out.println("total syubarray: "+ts);
    System.out.println("largest sum="+largest);
    System.out.println("smallest sum="+smallest);

   }

   //    kadanas algorithm for maximum subarray sum
   public static void kadanas(int numbers[]){
    int maxsum = Integer.MIN_VALUE;
    int currsum = 0;

    for(int i=0;i<=numbers.length-1;i++){
        currsum=currsum+numbers[i];

        if(currsum<0){
            currsum=0;
        }
        maxsum=Math.max(currsum,maxsum);
    }

    System.out.println("our maximum subarray sum is: "+maxsum);

   }


//trapping rain water
public static int trappedrainwater(int height[]){
    int n=height.length;
    int leftmax[]=new int[height.length];
    int rightmax[]=new int[height.length];

 //for left maximum boundary
  leftmax[0]=height[0];
 for(int i=1;i<n;i++){
 leftmax[i]=Math.max(height[i],leftmax[i-1]);
 }

 //for right maximum boundary
 rightmax[n-1]=height[n-1];
 for(int i=n-2;i>=0;i--){
    rightmax[i]=Math.max(height[i],rightmax[i+1]);
 }

 //main loop
 int trappedwater=0;
 for(int i=0;i<n;i++){
int waterlevel=Math.min(leftmax[i],rightmax[i]);
trappedwater+=waterlevel-height[i];

 }
 return trappedwater;
}

//buy and sell stocks

public static int buyandSellStock(int prices[]){
    int buyingprice=Integer.MAX_VALUE;
    int maximumProfit=0;
    for(int i=0;i<prices.length;i++){
        if(buyingprice<prices[i]){
       int profit=prices[i]-buyingprice;
      maximumProfit= Math.max(profit,maximumProfit);
        }
        else{
            buyingprice=prices[i];
        }
    }
    return maximumProfit;
}


//elements twice in the array- brute force approach o(n^2)

public static boolean checktwiceElement(int array[]){
    for(int i=0;i<array.length;i++){
        for( int j=i+1;j<array.length;j++){
            if(array[i]==array[j]){
            return true;
            }
        }
    }
    return false;
}
//elements twice in the array- best  approach o(n) using hashset
 public static boolean checktwiceElements(int array[]){
    HashSet <Integer> set =new HashSet<>();
    for(int i=0;i<array.length;i++){
        if(set.contains(array[i])){
            return true;
        }else{
            set.add(array[i]);
        }
    } 
 return false;
 }


 // finding element in ascending rotated array
 public static int findtarget( int array[],int target){
  int  start=0;
  int end=array.length-1;
  while(start<=end){
    int mid=(start+end)/2;
    if(array[mid]==target){
   return mid;
    }
    if(array[start]<=array[mid] && array[start]<=target && target<array[mid]){
     end=mid-1;
    }else{
        start=mid+1;
    }
  }
  return -1;
 }
 //finding unique triplet for sum=0
 public static void triplet(int nums[]){
  Set<List<Integer>> result=new HashSet<>();
  for(int i=0;i<nums.length-2;i++){
    for(int j=i+1;j<nums.length-1;j++){
        for(int k=j+1;k<nums.length;k++){
        if(nums[i]+nums[j]+nums[k]==0){
            List<Integer> triplet=new ArrayList<>();
            triplet.add(nums[i]);
            triplet.add(nums[j]);
            triplet.add(nums[k]);
            Collections.sort(triplet);
            result.add(triplet);
        }
        }
    }
  }
  for(List<Integer>triplet:result){
    System.out.println(triplet);
  }

 }


    public static void main(String[] args) {
        int height[]={4,2,0,6,3,2,5};
        int prices[]={7,1,5,3,6,4};
        int nums[]={-1,-2};
        
        // String menu[]= {"dosa","bhature","samosa","pulao"};
        // int marks[]={1,2,3,4,5,6,7,8};
        // int numbers[]={-2,-3,4,-1,-2,1,5,-3};
        // int key=7;
        // System.out.println(linearsearch(menu, key));
        // System.out.println(binarySearch(marks,key));

        // reverseArray(marks);
        // for(int i=0;i<marks.length;i++){
        //     System.out.print(marks[i]);
        // }

        // pair(marks);

        // Subarray(marks);
        kadanas(nums);
    //    System.out.println( trappedrainwater(height));
    //    System.out.println(buyandSellStock(prices));

    //    Scanner sc=new Scanner(System.in);
    //    System.out.println("enter length of array");
    //    int n=sc.nextInt();
    //    int array[]=new int[n];
    //    System.out.println("enter elements ");
    //    for(int i=0;i<n;i++){
    //      array[i]=sc.nextInt();
    //    }

        // System.out.println(checktwiceElement(array));
        // System.out.println(checktwiceElements(array));
        // System.out.println(findtarget(array, 3));
        // triplet(nums);

    }
}