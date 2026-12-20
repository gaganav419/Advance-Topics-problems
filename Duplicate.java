import java.util.HashSet;
import java.util.Scanner;
public class Duplicate{
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements: ");
        for(int i =0; i<n; i++){
            arr[i] += sc.nextInt();
        }

        HashSet<Integer> hs = new HashSet();
        HashSet<Integer> duplicates = new HashSet();

        for(int x : arr){
            if(!hs.add(x)){
                duplicates.add(x);
            }
        }
        System.out.println("Duplicates are : " + duplicates);
    }
}