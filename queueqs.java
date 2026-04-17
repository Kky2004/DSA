
import java.util.*;
import java.util.LinkedList;

public class queueqs {
    //  first non repeating character in stream
    public static void firstNonReapeating(String str){
        int freq[]=new int[26];
        Queue<Character> q=new LinkedList<>();

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            q.add(ch);
            freq[ch-'a']++;

            while(!q.isEmpty() && freq[q.peek()-'a']>1){
                q.remove();
            }
            if(q.isEmpty()){
                System.out.print(-1+" ");
            }else{
                System.out.print(q.peek());
            }
            System.out.println("");
        }
    }

    // interleave the two halves of queue
    public static void interleave(Queue<Integer> q){
        int size=q.size();
        Queue<Integer> firsthalf=new LinkedList<>();

        for(int i=0;i<size/2;i++){
            firsthalf.add(q.remove());

        }

        while(!firsthalf.isEmpty()){
            q.add(firsthalf.remove());
            q.add(q.remove());
        }
    }

    // reverse the queue
    public static void reverse(Queue<Integer>q){
        Stack<Integer> s=new Stack<>();

        while(!q.isEmpty()){
            s.push(q.remove());
        }

        while(!s.isEmpty()){
            q.add(s.pop());
        }
    }

    // stack using deque
    static class stack{
        Deque<Integer> deque=new LinkedList<>();

        public void push(int data){
            deque.addLast(data);
        }

        public int pop(){
            return deque.removeLast();
        }

        public int peek(){
            return deque.getLast();
        }
    }

    // queue using deque
    static class queue{
        Deque<Integer> deque=new LinkedList<>();

        public void add(int data){
            deque.addLast(data);
        }

        public int remove(){
            return deque.removeFirst();
        }

        public int peek(){
            return deque.getFirst();
        }
    }

    public static void main(String[] args) {
        String str="aabccxb";
        Queue<Integer> q=new LinkedList<>();
        Deque<Integer> deque=new LinkedList<>();
        deque.addFirst(1);
        deque.addFirst(2);
        deque.addLast(3);
        deque.addLast(4);
        System.out.print(deque);
        // q.add(1);
        // q.add(2);
        // q.add(3);
        // q.add(4);
        // q.add(5);
        // q.add(6);

        // interleave(q);
        // reverse(q);
        // while(!q.isEmpty()){
        //     System.out.println(q.peek());
        //     q.remove();
        // }

        // firstNonReapeating(str);
    }
    
}
