

public class tries {

    static class Node{
        Node children[]=new Node[26];
        boolean eow=false;
        int freq;

        public Node(){
            for(int i=0;i<children.length;i++){
                children[i]=null;
            }
            freq=1;
        }
    }

     public static Node root = new Node();

     public static void insert(String word){
        Node curr=root;
        for(int level=0;level<word.length();level++){
            int idx=word.charAt(level)-'a';
            if(curr.children[idx]==null){
                curr.children[idx]=new Node();
            }else{
                curr.children[idx].freq++;
            }
            curr=curr.children[idx];
        }
        curr.eow=true;
     }

     public static boolean search(String key){
        Node curr=root;
        for(int level=0;level<key.length();level++){
            int idx=key.charAt(level)-'a';
            if(curr.children[idx]==null){
                return false;
            }
            curr=curr.children[idx];
        }

        return curr.eow==true;
     }

      // wordbreak
      public static boolean wordbreak(String key){
        // base case
        if(key.length()==0){
            return true;
        }
        for(int i=1;i<=key.length();i++){
             if(search(key.substring(0,i)) && wordbreak(key.substring(i))){
                return true;
             }
        }

        return false;
       
      }

       // find unique prefix
       public static void findPrefix(Node root,String ans){
        if(root==null){
            return;
        }

        if(root.freq==1){
            System.out.println(ans);
            return;
        }

        for(int i=0;i<root.children.length;i++){
            if(root.children[i]!=null){
                findPrefix(root.children[i], ans+(char)(i+'a'));
            }
        }
       }

       // startwith search prefix in trie
       public static boolean startswith(String prefix){
        Node curr=root;
        for(int i=0;i<prefix.length();i++){
            int idx=prefix.charAt(i)-'a';
            if(curr.children[idx]==null){
                return false;
            }
            curr=curr.children[idx];
        }
        return true;
       }

        //count unique substrings
        public static int countNodes(Node root){
            if(root==null){
                return 0;
            }

            int count=0;
            for(int i=0;i<root.children.length;i++){
                if(root.children[i]!=null){
                    count+=countNodes(root.children[i]);
                }
            }
            return count +1;
        }


        // Longest word with all prefix in words
        public static String ans="";

        public static void longestWord(Node root,StringBuilder temp){
            if(root==null){
                return;
            }

            for(int i=0;i<26;i++){
                if(root.children[i]!=null && root.children[i].eow==true){
                    char ch = (char)(i+'a');
                    temp.append(ch);
                    if(temp.length()>ans.length()){
                        ans=temp.toString();
                    }
                    longestWord(root.children[i], temp);
                    temp.deleteCharAt(temp.length()-1);
                }
            }
        }
     public static void main(String[] args) {
        String[] words={"a","banana","app","appl","ap","apply","apple"};
        String prefix1="app";
        String prefix2="moon";
        String key="ilikesamsung";
        String str="ababa";
        // for(int i=0;i<str.length();i++){
        //     insert(str.substring(i));
        // }

        // System.err.println(countNodes(root));

        //  for(int i=0;i<words.length;i++){
        //     System.out.println(search(words[i]));
        // }

        // System.out.println(wordbreak(key));
        // root.freq=-1;
        // findPrefix(root, "");

        // System.out.println(startswith(prefix1));
        // System.err.println(startswith(prefix2));

        for(int i=0;i<words.length;i++){
            insert(words[i]);
        }
        longestWord(root, new StringBuilder(""));
        System.out.println(ans);

     }


    
}
