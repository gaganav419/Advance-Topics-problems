import java.util.*;
public class RemoveDuplicate {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter size: ");
         int size  = sc.nextInt();
        ArrayList<Integer> al = new ArrayList();
        System.out.println("Enter the elements: ");
        for(int i =0; i<=size; i++){
         int el = sc.nextInt();
         al.add(el);
        }


        LinkedHashSet<Integer> li = new LinkedHashSet(al);

      
        System.out.println(li);


    }
    
}
