
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;



public class hashset {

    // distinc elements
    public static int distinctele(int[] arr){
        HashSet<Integer> set=new HashSet<>();

        for(int i=0;i<arr.length;i++){
            set.add(arr[i]);
        }

        return set.size();
    }

    // union ans intersection
    public static void unionIntersection(int[] arr1, int[] arr2){
        HashSet<Integer> set=new HashSet<>();

        // union
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            set.add(arr2[i]);
        }
        System.out.println("union ="+set.size());
        for(Integer num:set){
            System.out.println(num);
        }
        System.out.println("Intersection is ");

        // Intersection
        set.clear();
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }
        int count =0;
        for(int i=0;i<arr2.length;i++){
            if(set.contains(arr2[i])){
                count++;
                System.out.println(arr2[i]);
                set.remove(arr2[i]);
            }
        }
        System.out.println(count);

    }

    // tickets journey
    public static String getstart(HashMap<String,String> map1){
        HashMap<String,String> revmap=new HashMap<>();

        for(String key: map1.keySet()){
            revmap.put(map1.get(key), key);
        }

        for(String key: map1.keySet()){
            if(!revmap.containsKey(key)){
                return key; //starting index
            }
        }
        return null;
    }

    public static void journey(HashMap<String,String> map1){
        String start=getstart(map1);

        System.out.print(start);
        for(String key:map1.keySet()){
            System.out.print("->"+map1.get(start));
            start=map1.get(start);
        }
        System.out.println("");
    }

    // largest subarray sum equals k
    public static int largestSubarray(int[] arr){
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int length=0;

        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
            if(map.containsKey(sum)){
                length=Math.max(length,j-map.get(sum));
            }else{
                map.put(sum, j);
            }
        }
        return length;
    }

    // subarray sum equals to k
    public static int subarraysum(int[] arr,int k){
        HashMap<Integer,Integer> map=new HashMap<>();
        map.put(0, 1);
        int sum=0;
        int ans=0;

        for(int j=0;j<arr.length;j++){
            sum+=arr[j];
            if(map.containsKey(sum-k)){
                ans+=map.get(sum-k);
            }else{
                map.put(sum, map.getOrDefault(sum, 0)+1);
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        HashSet<Integer> set=new HashSet<>();
        LinkedHashSet<Integer> lhs=new LinkedHashSet<>();
        TreeSet<Integer> tm=new TreeSet<>();

        set.add(3);
        set.add(5);
        set.add(4);
        set.add(3);
        set.add(2);

        lhs.add(3);
        lhs.add(5);
        lhs.add(4);
        lhs.add(3);
        lhs.add(2);

        tm.add(3);
        tm.add(5);
        tm.add(4);
        tm.add(3);
        tm.add(2);

       
        System.err.println(set);
        System.out.println(lhs);
        System.out.println(tm);
        // set.clear();
        System.err.println(set.size());
        System.err.println(set.isEmpty());

        // Iterator it=set.iterator();
        // while(it.hasNext()){
        //     System.out.println(it.next());
        // }

        // for(Integer num:set){
        //     System.out.println(num);
        // }

        // distinc elements
        int[] nums={4,3,2,5,6,7,3,4,2,1};
        System.out.println(distinctele(nums));

        // union and intersection
        int[] arr1={7,3,9};
        int[] arr2={6,3,9,2,9,4};
        unionIntersection(arr1, arr2);

        // tickets journey
        HashMap<String,String> map1=new HashMap<>();
        map1.put("chennai", "bengluru");
        map1.put("mumbai", "delhi");
        map1.put("goa", "chennai");
        map1.put("delhi", "goa");

        journey(map1);

        // largest subarray sum equal to 0
        int[] arr={15,-2,2,-8,1,7,10};
        System.out.println("largest subarray of sum 0 is of length "+largestSubarray(arr));


        // subarray sum equal k
        int[] array={10,2,-2,-20,10};
        System.out.println("total subarrays which sum is equal to k is "+subarraysum(array, -10));
        

    }
    
}
