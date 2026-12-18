import java.util.*;
public class DuplicateElements {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> al = new ArrayList();

        System.out.println("Enter the size: ");
        int n = sc.nextInt();
        System.out.println("Enter the elemets: ");
        for(int i =0; i<n; i++){
            int el = sc.nextInt();
            al.add(el);
        }

        HashSet<Integer> hs = new HashSet();
       System.out.print("Duplicate elements are : ");
        for(int x : al){
            if(!hs.add(x)){
                System.out.print(x);
            }
        }
    }
    
}
