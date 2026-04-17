public class Recursion {

//print number to decrement order
public static void printDec(int n){
    if(n==1){
        System.out.print(1);
        return;
    }
    System.out.print(n+" ");
    printDec(n-1);
}
//print number to increment order
public static void printInc(int n){
    if(n==1){
        System.out.print(1);
        return;
    }
   
    printInc(n-1);
     System.out.print(n+" ");
}


//print factorial of number n
public static int printFactorial(int n){
    if(n==0){
        return 1;
    }
    return n*printFactorial(n-1);
}

//print n natural numbers
public static int printSum(int n){
    if(n==1){
        return 1;
    }
    int sum=n+printSum(n-1);
    return sum;
}
//print fibonacci number
public static int fibonacci(int n){
    if(n==0 ){
        return 0;
    }
    if(n==1){
        return 1;
    }
    return fibonacci(n-1)+fibonacci(n-2);
}

//print sorted array
public static boolean isSorted(int arr[],int i){
    if(i==arr.length-1){
        return true;
    }
    if(arr[i]<=arr[i+1]){
        isSorted(arr, i+1);
    }
    return false;
}

//print first occurence
public static int firstOccur(int arr[],int i,int key){
    if(i==arr.length){
        return -1;
    }
    if(arr[i]==key){
        return i;
    }
    return firstOccur(arr, i+1, key);
}

//print last occurence
public static int lastOccur(int arr[],int i,int key){
    if(i==arr.length){
        return -1;
    }
    int isFound=lastOccur(arr, i+1, key);
    if(isFound==-1 && arr[i]==key){
    return i;
    }
    return isFound;

}

//print x^n
public static int calcPower(int x,int n){
    if(n==1){
        return x;
    }
    return x*calcPower(x, n-1);
}

//optimized code for power
public static int optimizedPow(int x,int n){
    if(n==0){
        return 1;
    }
    int power=optimizedPow(x, n/2);
    int powersq=power*power;
    if(n%2!=0){
         powersq=x*powersq;
    }
    return powersq;
}

// tilling problem
public static int tilingProblem(int n){
    if(n==0 || n==1){
        return 1;
    }
    int verticalways=tilingProblem(n-1);
    int horizantalways=tilingProblem(n-2);
    int totalways=verticalways+horizantalways;
    return totalways;

}

// removeduplicates
public static void removeduplicates(String str,int idx, StringBuilder newstr, boolean map[]){
    if(idx==str.length()){
        System.out.println(newstr);
        return;
    }
    char currchar = str.charAt(idx);
    if(map[currchar-'a']==true){
        removeduplicates(str, idx+1, newstr, map);
    }else{
        map[currchar-'a']=true;
        removeduplicates(str, idx+1, newstr.append(currchar), map);
    }
}
//friend pairing
public static int totways(int n){
    if(n==1 || n==2){
        return n;
    }
   int firstways=totways(n-1);
   int secondways=(n-1)*totways(n-2);
   return firstways+secondways;
}

// all occurences
public static int allOccurr(int arr[],int i,int key){
    if(i==arr.length){
        return -1;
    }
    if(arr[i]==key){
        System.out.print(i+" ");
        
    }
    return allOccurr(arr, i+1, key);
}


//convert number to string
 public static void numtoString(String str[],int i,String num, StringBuilder newString){
     
       if(i==num.length()){
        System.out.println(newString);
        return;
       }
       String ch=(str[num.charAt(i)-'0']+" "); 
       numtoString(str, i+1, num, newString.append(ch));


 }

 //convert to string
 static String digits[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
 public static void printDigit(int number){
    if(number==0){
        return;
    }
    int lastdigit=number%10;
    printDigit(number/10);
    System.out.print(digits[lastdigit]+" ");

 }

 //count length of string
 public static void countlengthstr(String str,int i,int count){
    if(i==count){
        System.out.print(count);
        return;
    }
    countlengthstr(str, i+1, count++);
    
 }

    public static void main(String[] args) {
        int n=5;
        int arr[]={3,2,4,5,6,2,7,2,2};
        // String str="appnaakamm";
        String str[]={"zero","one","two","three","four","five","six","seven","eight","nine"};
        // removeduplicates(str, 0, new StringBuilder(""), new boolean[26]);
        // printDec(n);
        // printInc(n);
       System.out.println(printFactorial(5));
       System.out.println(printSum(n));
       System.out.println(fibonacci(n));
       System.out.println(isSorted(arr, 0));
       System.out.println(firstOccur(arr, 0, 3));
       System.out.println(lastOccur(arr, 0, 3));
       System.out.println(calcPower(2, 10));
       System.out.println(optimizedPow(2, 5));
       System.out.println(tilingProblem(4));
       System.out.println(totways(6));
       allOccurr(arr, 0, 2);
       numtoString(str, 0, "2019", new StringBuilder(""));
       printDigit(2019);
       countlengthstr("khushboo", 0, 1);

    }
}
