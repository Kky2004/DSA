public class prac {
    public static void allString(String s){
     
       for(int i=0;i<s.length();i++){
          String sub="";
        for(int j=i;j<s.length();j++){
            sub=sub+s.charAt(j);
            System.out.println(sub);
        }
       }
       
    } 

    public static void main(String[] args) {
        String s="pwwke";
        allString(s);
    }
    
}
