import java.util.*;
public class CommonElements{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> al1 = new ArrayList();
        System.out.println("Enter the size: ");
        int size = sc.nextInt();

        System.out.println("Enter the elements: ");
        for(int i = 0; i<size; i++){
            int el  = sc.nextInt();
            al1.add(el);
        }
        
        System.out.println("Enter the size: ");
        int size2 = sc.nextInt();
        ArrayList<Integer> al2 = new ArrayList();
        System.out.println("ENter the elements: ");

        for(int i = 0; i<size2; i++){
            int ele = sc.nextInt();
            al2.add(ele);
        }

          al1.retainAll(al2);
        System.out.println(al1);

    }
}