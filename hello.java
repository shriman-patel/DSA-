import java.util.*;

public class hello {
public static void main(String[] args) {
String str =  "suhnai";

int arr[] = new int[]{1,1,2,4,1};
int i = 0;
int j =  arr.length-1;
while(i<=j){
    if(arr[i]!= arr[j]){
        System.out.print("this is not a palin");
        break;
    }
    i++;
    j--;
}
System.out.print("this is a palin");

}


        
    
}
