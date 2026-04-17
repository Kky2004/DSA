public class bitManipulation {

//for checking odd or even
public static void OddorEven(int n){
    int bitmask=1;
    if((n&1)==0){
        System.out.println("Even Number");
    }else{
        System.out.println("Odd Number");
    }
}

//get ith bit
public static int getIthbit(int n,int i){
    int bitmask=1<<i;
    if((n&bitmask)==0){
 return 0;
    }
    else{
        return 1;
    }
}

//setith bit
public static int setIthbit(int n,int i){
    int bitmask=1<<i;
    return n|bitmask;
}

//clearth bit
public static int clrBit(int n,int i){
    int bitmask=~(1<<i);
    return n&bitmask;
}

// updateith bit
public static int updateIthBit(int n, int i, int newBit){
    // if(newBit==0){
    //     return clrBit(n, i);
    // }else{
    //     return setIthbit(n, i);
    // }

    n = clrBit(n, i);
    int BitMask = newBit<<i;
    return n|BitMask;
}
//clear last i bits
public static int clrlastbit(int n,int i){
    int bitmask=(-1 )<<i;
    return n&bitmask;
}

// clear range of bits
public static int clrrangeBit(int n,int i,int j){
    int a=((~0)<<(j+1));
    int b=((1<<i)-1);
    int bitmask=a|b;
    return n&bitmask;
}
//check power of 2
public static boolean ispowerOfTwo(int n){
    return (n&(n-1))==0;
}

// count set bits
public static int countSetBits(int n){
    int count=0;
    while(n>0){
        if((n&1)!=0){
            count++;
        }
        n=n>>1;
    }
    return count;
}

//fast exponentiatin=on
public static int fastexpo(int a,int n){
    int ans=1;
    while(n>0){
    if((n&1)!=0){
        ans=ans*a;
    }
    a=a*a;
     n=n>>1;
    }
    return ans;
}
//Xor operation
public static int Xorcheck(int n){
  return n^n;
}

//swap two numbers without variable
public static void swap(int a,int b){
    a=a^b;
    b=b^a;
    a=b^a;
    System.out.println(a+","+b);
   
}
//add 1 to integer
public static int addInt(int n){
    return -(~n);
}
//uppercase to lowercase
public static char  uppertolower(char x){
 return (char)(x|(1<<5));
}








    public static void main(String[] args) {
        for(char ch='A';ch<='Z';ch++){
            System.out.println((char)(ch | ' '));
        }
        //and operator
        System.out.println(5&6);
        //or operator
        System.out.println(5|6);
        //xor operator
        System.out.println(5^6);
        //one's compliment
        System.out.println(~5);
        //left shift
        System.out.println(5<<2);
        //right shift
        System.out.println(6>>1);

        
        OddorEven(11);
        OddorEven(10);
       System.out.println( getIthbit(5, 2));
       System.out.println(setIthbit(5, 3));
       System.out.println(clrBit(5, 2));
       System.out.println(clrlastbit(15, 2));
       System.out.println(clrrangeBit(10, 2, 4));
       System.out.println(ispowerOfTwo(11));    
       System.out.println(countSetBits(10));
       System.out.println(fastexpo(3, 5));
       System.out.println(Xorcheck(5));
    swap(4, 5);
    System.out.println(addInt(2));
    System.out.println(uppertolower('A'));

    }
}
