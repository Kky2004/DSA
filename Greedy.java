import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class Greedy {


    // maximum activitis if end array is sorted
    public static void maximumAct(int[] start,int[] end){
        int maxact=0;
        ArrayList<Integer> list=new ArrayList<>();
         
        // select first activity 
        maxact=1;
        list.add(0);
        int lastend=end[0];
        for(int i=1; i<start.length;i++){
            if(start[i]>=lastend){
                maxact++;
                list.add(i);
                lastend=end[i];
            }
        }

        System.out.print("maximum activities are "+maxact+" ");
        for(int i=0;i<list.size();i++){
            System.out.print("A"+list.get(i)+" ");
        }
    }


    // maximum activities if end is not sorted
    public static void maximumActivities(int[] start, int[] end){
        int maxAct=0;
        ArrayList<Integer> ans=new ArrayList<>();
        int[][] activities=new int[start.length][3];

        // for sorting
        for(int i=0;i<start.length;i++){
            activities[i][0]=i;
            activities[i][1]=start[i];
            activities[i][2]=end[i];        
        }
        Arrays.sort(activities,Comparator.comparingDouble(o-> o[2]));

        maxAct=1;
        ans.add(activities[0][0]);
        int lastend=activities[0][2];
        for(int i=1; i<start.length;i++){
            if(activities[i][1]>=lastend){
                maxAct++;
                ans.add(activities[i][0]);
                lastend=activities[i][2];
            }
        }

        System.out.print("maximum activities are "+maxAct+" ");
        for(int i=0;i<ans.size();i++){
            System.out.print("A"+ans.get(i)+" ");
        }
    }


    // fractional knapsack problem
    public static int fractionalKnapsack(int[] val,int[] weight,int W){
        double[][] ratio = new double[val.length][2];
        for(int i=0;i<val.length; i++){
            ratio[i][0]=i;
            ratio[i][1]= val[i]/(double)weight[i];
        }

        // sorting ratio
        Arrays.sort(ratio,Comparator.comparingDouble(o -> o[1]));

        int capacity = W;
        int finalval=0;
        for(int i=ratio.length-1;i>=0;i--){
            int idx=(int)ratio[i][0];
            if(capacity>=weight[idx]){    //include full item
                finalval+=val[idx];
                capacity-=weight[idx];
            }else{
                finalval+=(ratio[i][1]*capacity);
                capacity=0;
                break;
            }
        }

        return finalval;
    }

    // minimum absolute differencea
    public static int minimumDiff(int[] A, int[] B){
        Arrays.sort(A);
        Arrays.sort(B);

        int minDiff=0;
        for(int i=0;i<A.length;i++){
            minDiff+=Math.abs(A[i]-B[i]);
        }
        return minDiff;
    }

    // Max length chain of pairs
    public static int MaxChainLength(int[][] pairs){
        Arrays.sort(pairs,Comparator.comparingDouble(o -> o[1]));
        int chainlength=1;
        int chainEnd=pairs[0][1];
        for(int i=0; i<pairs.length;i++){
            if(pairs[i][0]>chainEnd){
                chainlength++;
                chainEnd=pairs[i][1];
            }
        }
        return chainlength;
    }

    // Indians coins
    public static void indianCoin(Integer[] coins, int amount){
        Arrays.sort(coins,Comparator.reverseOrder());
        ArrayList<Integer> ans=new ArrayList<>();
        int count=0;
        for(int i=0;i<coins.length;i++){
            if(coins[i]<=amount){
                while(coins[i]<=amount){
                    count++;
                    ans.add(coins[i]);
                    amount-=coins[i];

                }

            }
        }
        System.out.println("count="+count);
        for(int i=0;i<ans.size();i++){
            System.out.print(ans.get(i)+" ");
        }
        System.out.println("");

    }

    static class Job{
        int id;
        int deadline;
        int profit;

        public void Job(int id,int deadline,int profit){
            this.id=id;
            this.deadline=deadline;
            this.profit=profit;
        }

    }

    // Job sequencing problem
    public static void jobsequencing(ArrayList<Job> jobs){
        Collections.sort(jobs,(a,b) -> b.profit-a.profit);
        ArrayList<Integer> seq=new ArrayList<>();
        int time=0;

        for(int i=0; i<jobs.size();i++){
            Job curr = jobs.get(i);
            if(curr.deadline>time){
                seq.add(curr.id);
                time++;
            }
        }

        System.out.println("total jobs are "+ seq.size());
        for(int i=0; i<seq.size();i++){
            System.out.print(seq.get(i)+" ");
        }
        System.out.println("");

    }


    // chocola problem
    public static void minChocolaCost(Integer[] vercost, Integer[] horcost){
        Arrays.sort(vercost,Collections.reverseOrder());
        Arrays.sort(horcost,Collections.reverseOrder());
        int h=0, v=0;
        int hp=1,vp=1;
        int cost=0;

        while(h<horcost.length && v<vercost.length){
            if(vercost[v]<=horcost[h]){   //horizontal cut
                cost+=(horcost[h]*vp);
                hp++;
                h++;

            }else{
                cost+=(vercost[v]*hp);
                vp++;
                v++;
            }
        }

        // horizontal cut
        while(h<horcost.length){
            cost+=(horcost[h]*vp);
            hp++;
            h++;
        }

        // vertical cut
        while(v<vercost.length){
            cost+=(vercost[v]*hp);
            vp++;
            v++;
        }

        System.out.println("min cost is "+cost);

    }
    public static void main(String[] args) {
        int start[]={1,3,0,5,8,5};
        int end[]={2,4,6,7,9,9};
        int[] val={60,100,120};
        int[] weight = {10,20,30};
        int W=50;
        int[] A={4,1,8,7};
        int[] B = {2,3,6,5};
        int[][] pairs={{5,24},{39,60},{5,28},{27,40},{50,90}};
        Integer[] coins={1,2,5,10,20,50,100,500,2000};
        Integer[] vercost={2,1,3,1,4};
        Integer[] horcost={4,1,2};

        // job sequencing problem
        int[][] jobinfo={{4,20},{1,10},{1,40},{1,30}};
        ArrayList<Job> jobs=new ArrayList<>();
        // for(int i=0; i<jobinfo.length;i++){
        //     jobs.add(new Job(i,jobinfo[i][0],jobinfo[i][1]));
        // }

        // jobsequencing(jobs);

        indianCoin(coins, 590);

        minChocolaCost(vercost, horcost);

        System.out.println(MaxChainLength(pairs));

        System.out.println(minimumDiff(A, B));

        System.out.println(fractionalKnapsack(val, weight, W));

        // maximumAct(start, end);
    }
    
}
