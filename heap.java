
import java.util.ArrayList;
import java.util.PriorityQueue;



public class heap {

    static class Heap{
        ArrayList<Integer> arr = new ArrayList<>();

        public  void add(int data){
            // add at last index
            arr.add(data);

            int x=arr.size()-1;  //x is child index
            int par=(x-1)/2;  //parent index

            while(arr.get(x)<arr.get(par)){
                // swap
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x=par;
                par = (x-1)/2;
            }
        }

        public int Peek(){
            return arr.get(0);
        }

        private void heapify(int i){
            int left=2*i+1;
            int right=2*i+2;
            int minIdx=i;

            if(left<arr.size() && arr.get(minIdx)>arr.get(left)){
                minIdx=left;
            }

            if(right<arr.size() && arr.get(minIdx)>arr.get(right)){
                minIdx=right;
            }

            if(minIdx!=i){
                // swap minIdx and i
                int temp=arr.get(i);
                arr.set(i,arr.get(minIdx));
                arr.set(minIdx, temp);

                heapify(minIdx);
            }
        }

        public int remove(){
            int data = arr.get(0);
            // step1 swap 1st and last node
            int temp=arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            // step2 remove last element
            arr.remove(arr.size()-1);

            // step3 heapify 
            heapify(0);

            return data;

        }

        public boolean isEmpty(){
            return arr.isEmpty();
        }
    }

    // Nearby cars problem
    static class Point implements Comparable<Point>{
        int idx;
        int x;
        int y;
        int distsq;

        public Point(int idx,int x, int y, int distsq){
            this.idx=idx;
            this.x=x;
            this.y=y;
            this.distsq=distsq;
        }

        @Override
        public int compareTo(Point p2){
            return this.distsq-p2.distsq;
        }


    }

    public static void nearbycars(int[][] pts, int k){
        PriorityQueue<Point> pq=new PriorityQueue<>();

        for(int i=0; i<pts.length;i++){
            int distsq=pts[i][0]*pts[i][0]+pts[i][1]*pts[i][1];
            pq.add(new Point(i, pts[i][0], pts[i][1], distsq));
        }

        for(int i=0;i<k;i++){
            System.out.println("c"+pq.remove().idx);
        }

    }

    // connecting n ropes
    public static int nropes(int[] ropes){
        PriorityQueue<Integer> pq=new PriorityQueue<>();
        int cost=0;

        for(int i=0;i<ropes.length;i++){
            pq.add(ropes[i]);
        }

        while(pq.size()>1){
            int min=pq.remove();
            int min2=pq.remove();
            cost+=min+min2;
            pq.add(min+min2);
        }

        return cost;
    }

    // k weakest soldier
    static class Row implements Comparable<Row>{
        int idx;
        int soldier;

        public Row(int idx,int soldier){
            this.idx=idx;
            this.soldier=soldier;
        }

        @Override
        public int compareTo(Row r2){
            if(this.soldier==r2.soldier){
                return this.idx-r2.idx;
            }else{
                return this.soldier-r2.soldier;
            }
        }
    }

    public static void weakestsoldier(int[][] army,int K){
        PriorityQueue<Row> pq=new PriorityQueue<>();
         
        for(int i=0;i<army.length;i++){
            int count =0;
            for(int j=0;j<army[0].length;j++){
                count+=army[i][j]==1?1:0;
            }

            pq.add(new Row(i, count));
        }

        for(int i=0;i<K;i++){
            System.out.println("R"+pq.remove().idx);
        }
    }


    // sliding window maximum
    static class pair implements Comparable<pair>{
        int val;
        int idx;

        public pair(int val,int idx){
            this.val=val;
            this.idx=idx;
        }

        @Override
        public int compareTo(pair p2){
            return p2.val-this.val;
        }
    }

    public static void windowMax(int[] arr,int k){
        PriorityQueue<pair> pq=new PriorityQueue<>();
        int[] ans=new int[arr.length-k+1];

        for(int i=0;i<k;i++){
            pq.add(new pair(arr[i], i));
        }
        ans[0]=pq.peek().val;
        for(int i=k;i<arr.length;i++){
            while(!pq.isEmpty() && pq.peek().idx<=(i-k)){
                pq.remove();
            }

            pq.add(new pair(arr[i], i));
            ans[i-k+1]=pq.peek().val;
        }

        for(int i=0; i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }

    }
    
    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(4);
        h.add(1);
        h.add(5);
        h.add(2);
        h.add(3);

        while(!h.isEmpty()){
            System.out.println(h.Peek()+" ");
            h.remove();
        }

        // Nearby cars
        int[][] pts={{3,3},{5,-1},{-2,4}};
        int k=2;
        nearbycars(pts, k);

        int[] ropes={2,3,3,4,6};
        System.out.println("minimum cost of connecting ropes is "+nropes(ropes));

        // k weakest soldier
        int[][] army ={{1,0,0,0},{1,1,1,1},{1,0,0,0},{1,0,0,0}};
        int K=2;
        weakestsoldier(army, K);

        // sliding window maximum
        int[] arr={1,3,-1,-3,5,3,6,7};
        windowMax(arr, 3);


        
    }
}
