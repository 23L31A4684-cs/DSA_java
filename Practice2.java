import java.util.*;
public class ThreeSum{
public static void threeSum(int[]num,int tar){
    Arrays.sort(num);
    // n value teesukovali why because array iterate using for loop chessinappudu array length batti loop iterate avvutaadi kaabatti
    int n=num.length; 
    for(int i=0;i<n-2;i++){
        // duplicates in an array skip cheyyadaniki.
        if(i>0&&num[i]==num[i-1]){
            continue;
        }
        int left=i+1,right=n-1; 
        while(left<right){
            int sum=num[i]+num[left]+num[right];
            if(sum==tar){
                System.out.println(num[i]+" "+num[left]+" "+num[right]);
                // left pointer annedhi right pointer kanna thakkuvva undi and array lo left pointer and left +1 point chesse value rendu same eithe :-
                while(left<right&&num[left]==num[left+1]){
                    left++; // left pointer increment avvali
                }
                // left pointer annedhi right pointer kanna thakkuvva undi and array lo right pointer and right-1 point chesse value rendu same eithe :-
                while(left<right&&num[right]==num[right-1]){
                    right--; // right pointer decrement avvali
                }
                // both loops are failed then:-
                left++;
                right--;
            // sum anedhi target kana takakuva unte:-
            }else if(sum<tar){
                left++; // left pointer increment cheyyali
            }else{
                right--;
            }
        }
    }
}
public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[]arr=new int[n];
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
    }
    int target=sc.nextInt();
    threeSum(arr,target);
}
}
