


public class LinkedList {
    public static class Node{
        int data;
        Node next;
    
    public Node(int data){
        this.data=data;
        this.next=null;
    }
    }
    public static Node head;
    public static Node tail;
    public static int size; 
    
    public void addFirst(int data){
        //step1=create new node
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        //step2=newNode next=head
        newNode.next=head;

        //step3=head=newNode
        head=newNode;
    }

    public void addLast(int data){
        Node newNode=new Node(data);
        size++;
        if(head==null){
            head=tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;

    }

//add in the middle
public void addMiddle(int data,int idx){
    if(idx==0){
        addFirst(data);
        return;
    }
    Node newNode=new Node(data);
    size++;

    int i=0;
     Node temp=head;
     while(i<idx-1){
      temp=temp.next;
      i++;
     }
     newNode.next=temp.next;
      temp.next=newNode;
}

// remove first
public int removeFirst(){
    if(size==0){
        System.out.print("Linked List is empty");
        return Integer.MIN_VALUE;
    }
    if(size==1){
        int val = head.data;
        head=tail=null;
        size=0;
    }
    int val = head.data;
    head = head.next;
    size--;
    return val;
}


// remove last
public int removeLast(){
    if(size==0){
        System.out.println("ll is empty");
        return Integer.MIN_VALUE;
    }else if(size==1){
        int val=head.data;
        head=tail=null;
        size=0;
    return val;
    }
 Node prev=head;
 for(int i=0;i<size-2;i++){
 prev=prev.next;
 
 }
 int val=prev.next.data;
 prev.next=null;
 tail=prev;
 size--;
 return val;
}

    public void print(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    //search key in linked list
    public int itrsearch(int key){
        Node temp=head;
        int i=0;
        while(temp!=null){
            if(temp.data==key){
                return i;
            }
           
            temp=temp.next;
             i++;
        }
        return -1;
    }

    // recursive search
    public int helper(Node head,int key){
        if(head==null){
            return -1;
        }

        if(head.data==key){
            return 0;
        }
        int idx=helper(head.next,key);
        if(idx==-1){
            return -1;
        }
        return idx+1;
    }
    public int recsearch(int key){
        return helper(head,key);
    }

     //reverse a linked list
     public void reverse(){
        Node prev=null;
        Node curr=tail=head;
        Node next;
     
     while(curr!=null){
     next=curr.next;
     curr.next=prev;
     prev=curr;
     curr=next;

     }
     head=prev;
    }
   
    // delete Nth node from end
    public void removeNthNodefrmEnd(int n){
        //calculate size of linked list
        int size=0;
        Node temp=head;
        while(temp!=null){
            temp=temp.next;
            size++;
        }
       //check if Nth node is head;
       if(n==size){
        head=head.next;
        return;
       }

       //size-n;
       int i=1;
       int iTofind=size-n;
       Node prev=head;
       while(i<iTofind){
        prev=prev.next;
        i++;
       }
       prev.next=prev.next.next;
       

    }


    //palindrome check in linked list
    public Node findMid(Node head){
        Node slow =head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public boolean checkpallindrome(){
        if(head==null || head.next==null){
            return true;
        }
        // find mid
        Node midnode = findMid(head);

        // reverse half linkedlist
        Node prev = null;
        Node curr = midnode;
        Node next;
        while(curr!=null){
            next = curr.next;
            curr.next = prev;
            prev =curr;
            curr=next;
        }
        // right head
        Node right =prev;
        Node left = head;

        // check both half
        while(right!=null){
            if(left.data!=right.data){
                return false;
            }
            left=left.next;
            right=right.next;
        }
        return true;

    }

    //detecting cycle in linked list
    public boolean isCycle(){
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return true;
            }
        }
        return false;
    }

    public void removecycle(){
        // detect cycle
        Node slow=head;
        Node fast =head;
        boolean cycle=false;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next;
            if(slow==fast){
                cycle = true;
                break;
            }
        }

        if(cycle == false){
            return;
        }
        // find meeting point
        slow = head;
        Node prev = null;
        while(slow!=fast){
            prev=fast;
            slow=slow.next;
            fast=fast.next;
        }
        // remove cycle
        prev.next=null;
    }

    // merge sort
    public Node getmid(Node head){
        Node slow = head;
        Node fast = head.next;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    public Node merge(Node head1,Node head2){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;
        while(head1!=null && head2!=null){
            if(head1.data<=head2.data){
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }else{
                temp.next=head2;
                head2=head2.next;
                temp = temp.next;
            }
        }

        while(head1!=null){
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while(head2!=null){
            temp.next= head2;
            head2=head2.next;
            temp =temp.next;
        }

        return mergedLL.next;
    }
    public Node mergesort(Node head){
        // base case
        if(head==null || head.next==null){
            return head;
        }
        // find mid
        Node mid = getmid(head);

        // left half and right half
        Node righthead = mid.next;
        mid.next=null;
        Node newleft = mergesort(head);
        Node newright= mergesort(righthead);

        // merge linked list
        return merge(newleft, newright);
    }


    //zig zag approach
    //find mid
    public void Node(){
        Node slow=head;
        Node fast=head.next;
       while(fast!=null && fast.next!=null){
        slow=slow.next;
        fast=fast.next.next;
       } 
     Node mid= slow;

       //reverse second half
        Node curr=mid.next;
        mid.next=null;
        Node prev=null;
        Node next;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }

        //merge alternatively zig-zag merge
         Node left= head;
         Node right=prev;
         Node nextl;
         Node nextR;
         while(left!=null && right!=null){
            nextl=left.next;
            left.next=right;
            nextR=right.next;
            right.next=nextl;

            //update
            left=nextl;
            right=nextR;
         }

    }
  



    


    
    public static void main(String[] args) {
        //create linked list 
        // LinkedList<Integer>ll=new LinkedList<>();
        LinkedList ll=new LinkedList();
        ll.print();
        ll.addFirst(3);
        ll.print();
        ll.addLast(1);
        ll.print();
        ll.addLast(2);
        ll.print();
        ll.addLast(4);
        ll.print();
        // ll.addMiddle(9, 2);
        //  ll.print();
        //  System.out.print(ll.removeFirst());
        //  ll.removeLast();
        // System.err.println( ll.recsearch(5));
        //  System.err.println(ll.recsearch(10));

        // ll.removeNthNodefrmEnd(3);
        // ll.print();

        // System.out.println(ll.checkpallindrome());
        ll.head=ll.mergesort(ll.head);
        ll.print();

       
    }
}
