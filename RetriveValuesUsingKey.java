import java.util.HashMap;
import java.util.Scanner;
public class RetriveValuesUsingKey {
      public static void main(String[] args){
         
        Scanner sc = new Scanner(System.in);

        HashMap<Integer,String> hm = new HashMap<>();

        System.out.println("enter size: ");
        int n = sc.nextInt();

        for(int i= 0;i<n; i++){
            System.out.println("enter key: ");
            int key = sc.nextInt();
            System.out.println("enter the value: ");
            String value = sc.next();
            hm.put(key,value);
        }
        System.out.println("Enter the key: ");
        int s = sc.nextInt();

        if(hm.containsKey(s)){
            System.out.println(hm.get(s));
        } else {
            System.out.println("Values is not found");
        }
      }
}
