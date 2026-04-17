
import java.util.Comparator;
import java.util.PriorityQueue;



public class Priorityqueue {

    static class student implements Comparable<student>{
        String name;
        int rank;

        public  student(String name, int rank){
            this.name=name;
            this.rank=rank;
        }

        @Override
        public int compareTo(student s2){
            return this.rank-s2.rank;
        }
    }

    public static void main(String[] args) {
        //PriorityQueue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder()); //for descending order
        PriorityQueue<student> pq=new PriorityQueue<>(Comparator.reverseOrder());

        pq.add(new student("A",5));
        pq.add(new student("B",4));
        pq.add(new student("C",1));
        pq.add(new student("D",2));

        while(!pq.isEmpty()){
            System.out.println(pq.peek().name+"->"+pq.peek().rank);
            pq.remove();
        }
        
    }
    
}
