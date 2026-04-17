import java.util.*;
import java.util.LinkedList;
public class queue {


    static class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    
    static class queues{
        static int arr[];
        static int size;
        static int rear;
        static int front;
        
        
        public queues(int n){
            arr = new int[n];
            size=n;
            rear=-1;
            front=-1;
        }

        public static boolean isEmpty(){
            return rear==-1 && front==-1;
        }

        public static boolean isFull(){
            return (rear+1)%size==front;
        }

        public static void add(int data){
            if(isFull()){
                System.err.println("queue is full");
                return;
            }

            // first element
            if(front==-1){
                front=0;
            }

            rear=(rear+1)%size;
            arr[rear]=data;
        }

        public static int remove(){
            if(isEmpty()){
                System.err.println("empty queue");
                return -1;
            }
            int val = arr[front];
            // for(int i=0;i<rear;i++){
            //     arr[i]=arr[i+1];
            // }
            if(rear==front){
                rear=front=-1;
            }else{
                front=(front+1)%size;
            }
            
            return val;
        }

        public static int peek(){
            if(isEmpty()){
                System.err.println("empty queue");
                return -1;
            }

            return arr[front];
        }





    }

    // queue using linkedlist
    static class QueueLL{
        static Node head;
        static Node tail;

        public QueueLL(){
        head=null;
        head=null;
        }

        public static  boolean  isEmpty(){
            return head==null && tail==null;
        }

        public static void add(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=tail=newNode;
                return;
            }
            tail.next=newNode;
            tail=newNode;
        }

        public static int remove(){
            if(isEmpty()){
                System.out.println("queue id empty");
                return -1;
            }
            int val = head.data;
            if(tail==head){
                head=tail=null;
            }else{
                head=head.next;
            }
            return val;
        }

        public static int peek(){
            return head.data;
        }

        
    }

    // queue using two stacks
    static class Queuestack{
       static Stack<Integer> s1;
       static Stack<Integer> s2;
    
        public void Queuestack(){
            s1=new Stack<>();
            s2=new Stack<>();
        }
         public static boolean isEmpty(){
            return s1.isEmpty();
         }

         //for add
        //  Approach 1
         public static void Add(int data){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            s1.push(data);


            while(!s2.isEmpty()){
                s1.push(s2.pop());
            }
            
         }
         
         //for remove
         public static int remove(){
            if(isEmpty()){
                return -1;
            }
            return s1.pop();
         }

         //for peek
         public static int peek(){
            if(isEmpty()){
                return -1;
            }
            return s1.peek();
         }

        //  Approach 2
        // for add
        public static void add(int data){
            s1.push(data);
        }

        public static int Remove(){
            if(s1.isEmpty()){
                return -1;
            }
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int val = s2.pop();

            while(!s2.isEmpty()){
                s1.push(s1.pop());
            }
            return val;
        }

        public static int Peek(){
            if(s1.isEmpty()){
                return -1;
            }
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
            int val = s2.peek();

            while(!s2.isEmpty()){
                s1.push(s1.pop());
            }
            return val;

        }


          
    }

    // stack using two queues
    static class Stacks{
        static Queue<Integer> q1=new LinkedList<>();
        static Queue<Integer> q2=new LinkedList<>();

        public static boolean isEmpty(){
            return q1.isEmpty() && q2.isEmpty();
        }

        public static void push(int data){
            if(!q1.isEmpty()){
                q1.add(data);
            }else{
                q2.add(data);
            }
        }

        public static int pop(){
            int top=-1;
            if(!q1.isEmpty()){
                while(!q1.isEmpty()){
                    top=q1.remove();
                    if(q1.isEmpty()){
                        break;
                    }
                    q2.add(top);
                }
            }else{
                while(!q2.isEmpty()){
                    top=q2.remove();
                    if(q2.isEmpty()){
                        break;
                    }
                    q1.add(top);
                }
            }

            return top;
        }

        public static int peek(){
            int top=-1;
            if(!q1.isEmpty()){
                while(!q1.isEmpty()){
                    top=q1.remove();
                    q2.add(top);

                }
            }else{
                while(!q2.isEmpty()){
                    top=q2.remove();
                    q1.add(top);
                }
            }
            return top;
        }
    }

    public static void main(String[] args) {
        // QueueLL q=new QueueLL();
        // Queue<Integer> qu = new LinkedList<>();
        // Queue<Integer> queue = new ArrayDeque<>();
        Stacks s=new Stacks();
        s.push(1);
        s.push(2);
        s.push(3);
        // qu.add(1);
        // qu.add(2);
        // qu.add(3);

        while(!s.isEmpty()){
            System.err.println(s.peek());
            s.pop();
        }
        
    }
    
}
