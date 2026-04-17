public class Arrays {

    public static void pairs(int[] arr){
        int tp=0;
        for(int i=0;i<arr.length;i++){
            int curr=arr[i];
            for(int j=i+1;j<arr.length;j++){
                System.err.print("("+curr+","+arr[j]+")");
                tp++;
            }
            System.err.println("");
        }
        System.err.println("total pairs is d"+tp);
    }

    //max subarray sum
    public static void maxsubarray(int[] arr){
        int maxsum=Integer.MIN_VALUE;
        int[] prefix=new int[arr.length];
        prefix[0]=arr[0];

        for(int i=1;i<arr.length;i++){
            prefix[i]=prefix[i-1]+arr[i];
        }

        for(int i=0;i<arr.length;i++){
            int start=i;
            for(int j=i;j<arr.length;j++){
                int end=j;
                int currsum=start==0? prefix[end] : prefix[end]-prefix[start-1];
                maxsum=Math.max(maxsum,currsum);
            }
        }
        System.out.print("maximum subarray sum is "+maxsum);
    }

    //kadanas algorithm
    public static void kadanas(int[] arr){
        int curr=0;
        int maxsum=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++){
            curr+=arr[i];
            if(curr<0){
                curr=0;
            }
            maxsum=Math.max(curr,maxsum);
        }
        System.out.println("maxsubarray sum is "+maxsum);
    }

    public static void main(String[] args) {
        int[] array={1,-2,6,-1,3};
        // pairs(array);
        maxsubarray(array);
    }
    
}
