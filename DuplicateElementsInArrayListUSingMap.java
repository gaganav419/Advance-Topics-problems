import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class DuplicateElementsInArrayListUSingMap {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int n = sc.nextInt();
        System.out.println("Enter the elements: ");
        ArrayList<Integer> al = new ArrayList();

        for(int i=0; i<n; i++){
            al.add(sc.nextInt());
             }

             HashMap<Integer,Integer> hm = new HashMap();

             for(int x : al){
                hm.put(x,hm.getOrDefault(x,0)+1);
             }
             for(Map.Entry<Integer,Integer> entry : hm.entrySet())
            {
                if(entry.getValue() > 1){
                    System.out.println("duplicates are : " + entry.getKey());
                }
             }

    }
    
}
