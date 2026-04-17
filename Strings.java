import java.util.HashSet;

public class Strings {
    public static void printletters(String str){
        for(int i=0;i<str.length();i++){
            System.out.print(str.charAt(i)+" "); 
        }
        System.out.println();
    }


  //palindrome check
  public static boolean palindroncheck(String str){
  for(int i=0;i<str.length()/2;i++){
    int n=str.length();
    if(str.charAt(i)!=str.charAt(n-1-i)){
        return false;
    }
    
  }
  return true;
  }

  //get shortest path
  public static float getshortestpath(String str){
  int x=0;
  int y=0;
  for(int i=0;i<str.length();i++){
    char dir=str.charAt(i);
    //for north
    if(dir=='N'){
        y++;
    }
    //for south
    else if(dir=='S'){
        y--;
    }
    //for East
    else if(dir=='E'){
        x++;

    }
    //for west
    else{
        x--;
    }
    
  }
  int X2=x*x;
  int Y2=y*y;
    return  (float)Math.sqrt(X2+Y2);

  }
  //for finding substring
  public static String substring(String str, int si,int ei){
    String newString="";
    for(int i=si;i<ei;i++){
        newString+=str.charAt(i);
    }
    return newString;
  }
  // for finding largest string
  public static String largestString(String fruits[]){
String largest=fruits[0];
for(int i=1;i<fruits.length;i++){

if(largest.compareTo(fruits[i])<0){
largest=fruits[i];
}
}
return largest; 
  }
  //convert first letter to uppercase
public static String toUppercase(String str) {
    StringBuilder sb = new StringBuilder("");
    char ch = Character.toUpperCase(str.charAt(0));
    sb.append(ch);

    for (int i = 1; i < str.length(); i++) {
        if (str.charAt(i-1) == ' ' && i < str.length()) {
        
            sb.append(Character.toUpperCase(str.charAt(i)));
        } else {
            sb.append(str.charAt(i));
        }
    }

    return sb.toString();
}

//compress string
public static String compress(String str){
    StringBuilder sb=new StringBuilder("");
    for(int i=0; i<str.length();i++){
        Integer count=1;
        while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
            count++;
            i++;
        }
        sb.append(str.charAt(i));
        if(count>1){
            sb.append(count.toString());
        }
    }
return sb.toString();
}


//count lowercase
public static int countLowercase(String str){
    int count=0;
    for(int i=0;i<str.length();i++){
        if(str.charAt(i)=='a'||str.charAt(i)=='e'||str.charAt(i)=='i'||str.charAt(i)=='o'||str.charAt(i)=='u'){
count++;
i++;
        }
    }
    return count;
}
 
//anagrams check
public static boolean anagramCheck(String str1,String str2){
    HashSet <String> set= new HashSet<>();
    if(str1.length()==str2.length()){
     for(int i=0;i<str1.length();i++){
    //  set.add(str1.charAt(i));
     }
     for(int j=0;j<str2.length();j++){
        if(!set.contains(str2.charAt(j))){
         return false;
        }
       
     }
      return true;
    

    }
     return false;

}

 
    public static void main(String[] args) {
        
        String str="khushboo";
        String str1="neha";
        String str2="khushboo";
        System.out.println(str.replace("h", " "));
        String firstname="Umbrella";
        String fruits[]={"apple","mango","banana"};
        firstname.charAt(0);
        printletters(firstname);
       System.out.println(palindroncheck(firstname)); 
       System.out.println(getshortestpath(firstname));
       System.out.println(substring(firstname, 0, 5));
       System.out.println(largestString(fruits));

       //String builder in mutable
       StringBuilder sb=new StringBuilder("");
       for(char ch='a';ch<'z';ch++){
        sb.append(ch);
       }
       System.out.println(sb);
       System.out.println(toUppercase(firstname));
       System.out.println(compress(firstname));
           System.out.println(countLowercase(firstname));
  
    }
} 
;