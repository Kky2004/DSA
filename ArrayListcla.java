import java.util.*;



public class ArrayListcla {
    public static void swap(List<Integer>list,int idx1,int idx2){
        int temp=list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,list.get(idx1));
    }

    //container with most water
    // brute force approach
    public static int mostWater(ArrayList<Integer>height){
    //     int maxArea=0;
    //     for(int i=0;i<height.size();i++){
    //         for(int j=i+1;j<height.size();j++){
    //         int minHeight=Math.min(height.get(i),height.get(j));
    //         int width=j-i;
    //         int Area=minHeight*width;
    //         maxArea=Math.max(Area, maxArea);
        
    //     }
    // }
    // return maxArea;

    //two pointer technique(optimized approach)
     int maxArea=0;
     int lp=0;
     int rp=height.size()-1;
     while(lp<rp){
        int heights=Math.min(height.get(lp),height.get(rp));
        int width=rp-lp;
        int currArea=heights*width;
        maxArea=Math.max(maxArea,currArea);
        if(height.get(lp)<height.get(rp)){
          lp++;
        }else{
            rp--;
        }
        
     }
     return maxArea;

    }


    //two parisum1

    public static boolean pairSum1(ArrayList<Integer>list,int target){
        int lp=0;
        int rp=list.size()-1;
        while(lp<rp){
        if(list.get(lp)+list.get(rp)==target){
            return true;
        }else if(list.get(lp)+list.get(rp)>target){
            rp--;
        }else{
           lp++;
        }
        }
        return false;
    }

    //for sorted and rotated array or list
    public static boolean rotatedSorted(ArrayList<Integer>list,int target){
        //find pivot point or breaking point in list
        int bp=-1;
        for(int i=0;i<list.size()-1;i++){
            if(list.get(i)>list.get(i+1)){
                bp=i;
                break;
            }
        }
        //initialize left and right pointer
        int rp=bp;
        int lp=bp+1;
        int n=list.size();
        while(lp!=rp){
            if((list.get(lp)+list.get(rp))==target){
                return true;
            }
             if ((list.get(lp)+list.get(rp))>target) {
                rp=(n+rp-1)%n;
                
            }else{
                lp=(lp+1)%n;
            }
        }
        return false;

    }
    public static void main(String[] args) {
        ArrayList<Integer>list=new ArrayList<>();
        list.add(11);
        list.add(15);
        list.add(6);
        list.add(8);
        list.add(9);
        list.add(10);
        // System.out.println(pairSum1(list, 5));
        System.out.println(rotatedSorted(list, 16));
        // swap(list, 1, 2);
    //    height.add(1);
    //    height.add(8);
    //    height.add(6);
    //    height.add(2);
    //    height.add(5);
    //    height.add(4);
    //    height.add(8);
    //    height.add(3);
    //    height.add(7);
    //    System.out.println(mostWater(height));

       
       
        
 
    }
    
}
