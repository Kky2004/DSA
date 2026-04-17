import java.util.*;

 public class hashmap1{

    public static void majorityElement(int[] nums){
       HashMap<Integer,Integer> map=new HashMap<>();

       for(int i=0;i<nums.length;i++){
        int num=nums[i];
        map.put(nums[i],map.getOrDefault(num, 0)+1);
       }
      
       int n=nums.length; 
       for(Integer key: map.keySet()){
        if(map.get(key)>n/3){
      System.out.println(key);
        }
       }
    } 

    //valid anagram
    public static boolean isAnagram(String s, String t){
  HashMap<Character,Integer>map=new HashMap<>();
  if(s.length()!=t.length()){
    return false;
  }

  for(int i=0;i<s.length();i++){
    char ch=s.charAt(i);
    map.put(ch,map.getOrDefault(ch, 0)+1);
  }

  for(int i=0;i<t.length();i++){
    char ch=t.charAt(i);
    if(map.get(ch)!=null){
      if(map.get(ch)==1){
        map.remove(ch);
      }
      else{
        map.put(ch,map.get(ch)-1);
      }
    }
      else{
        return false;
      }

    
  }
  return map.isEmpty();

    }

    public static void main(String[] args){
        int[] nums={1,3,2,5,1,3,1,5,1};
        String s="keen";
        String k="knee";
        majorityElement(nums);
        System.err.println(isAnagram(s, k));


    }
  }
    

