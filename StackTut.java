import java.util.*;

public class StackTut {
    public static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }

    }
    // static class Stack{

//     //stack using arraylist


//    static ArrayList<Integer>list=new ArrayList<>();

// public boolean isEmpty(){
//     return list.size()==0;
// }

//    //push operation
//    public void push(int data){
//     list.add(data);
//    }

//    //pop oporation
//    public int pop(){
//     if(isEmpty()){
//         return -1;
//     }
//      int top=list.get(list.size()-1);
//        list.remove(list.size()-1);
//        return top;
//    }

//    //peek operation
//    public int peek(){
//     if(isEmpty()){
//         return -1;
//     }
//     return list.get(list.size()-1);
//    }


//liked list implementation

// static Node head=null;

// public static boolean isEmpty(){
//     return head==null;
// }

// //push operation

// public static  void push(int data){
//       Node newNode=new Node(data);
//     if(isEmpty()){
//        head=newNode;
//        return;
//     }
  
//     newNode.next=head;
//     head=newNode;
// }


// //pop operation
// public static int pop(){
//     if(isEmpty()){
//         return -1;
//     }

//     int val=head.data;
//     head=head.next;
//     return val;
// }

// //peek operation

//  public static int peek(){
//  if(isEmpty()){
//     return -1;

//  }
//  return head.data;

 
//  }
//     }
      

//push at Bottom

public static void pushAtBottom(Stack<Integer>s,int data){
      if(s.isEmpty()){
        s.push(data);
        return;
      }

     int top= s.pop();
      pushAtBottom(s, data);
      s.push(top);
}


//Reverse a string
public static String reverseString(String str){
    Stack<Character>s=new Stack();
    int idx=0;
    while(idx<str.length()){
        s.push(str.charAt(idx));
        idx++;
    }

    StringBuilder sb=new StringBuilder("");
    while(!s.isEmpty()){
          char curr=s.pop();
          sb.append(curr);
    }
    return sb.toString();
}

//reverse a stack
public static void reverseStack(Stack<Integer>s){
       if(s.isEmpty()){
        return;
       }
    int top= s.pop();
    reverseStack(s);
    pushAtBottom(s, top);
}

  //stock span probelem
  public static void stockspan(int[] stock,int[] span){
    Stack<Integer>s=new Stack<>();
    span[0]=1;
    s.push(0);
    for(int i=1;i<stock.length;i++){
        int currPrice=stock[i];
        while(!s.isEmpty() && currPrice>=stock[s.peek()]){
            s.pop();
        }
        if(s.isEmpty()){
            span[i]=i+1;
        }else{
            int prevhigh=s.peek();
            span[i]=i-prevhigh;
        }
        s.push(i);
    }
  }

  //next greater element
  public static void nextGreater(int[] arr,int[] nextgreat){
    Stack<Integer>s=new Stack<>();
    for(int i=arr.length-1;i>=0;i--){
    while(!s.isEmpty() && arr[i]>=arr[s.peek()]){
         s.pop();
    }
    if(s.isEmpty()){
        nextgreat[i]=-1;
    }else{
        nextgreat[i]=arr[s.peek()];
    }
s.push(i);
}
  }

//valid paranthesis

public static boolean isValid(String str){
    Stack<Character> s=new Stack();
    for(int i=0;i<str.length();i++){
      char ch=str.charAt(i);
      if(ch=='(' || ch=='{' || ch=='['){
        s.push(ch);
      } else{
            if(s.isEmpty()){
               return false;
           }
           if((s.peek()=='(' && ch==')')||(s.peek()=='{' && ch=='}') ||(s.peek()=='[' && ch==']')){
                 s.pop();
           }else{
                  return false;
           }
     
      } 
    }
      if(s.isEmpty()){
        return true;
      }
      return false;
    
}


//check duplicates

public static boolean isDuplicate(String str){
    Stack<Character> s=new Stack<>();
    for(int i=0;i<str.length();i++){
        char ch=str.charAt(i);
        // for closing
         if(ch==')'){
            int count=0;
            while(s.peek()!='('){
                    s.pop();
                    count++;
            }
            if(count<1){
                return true;//duplicate exist
            }else{
                s.pop(); //pair
            }
         }
         else{
            //for openinng
         s.push(ch);
         }
    
    }
    return false;
}
  





        public static void main(String[] args) {
            // Stack s=new Stack();
            Stack<Integer>s=new Stack<>();
            String str="((a+b))";
             System.out.println(isValid(str));
             System.out.println(isDuplicate(str));
            
            int[] stock={100,80,60,70,60,85,100};
            int []span=new int[stock.length];
            int[]arr={6,8,0,1,3};
            int[] nextgreat=new int[arr.length];
                 stockspan(stock, span);
                 nextGreater(arr, nextgreat);
                
            for(int i=0;i<span.length;i++){
                System.out.println(span[i]);
            }

            //print for next greater element
            for(int i=0;i<nextgreat.length;i++){
                System.out.println(nextgreat[i]);
            }
      
            s.push(1);
            s.push(2);
            s.push(3);
            pushAtBottom(s, 4);
              System.out.println(reverseString(str));
              reverseStack(s);
            while(!s.isEmpty()){
              System.out.println(s.peek());
              s.pop();
            }  
        }
    
    }
    

