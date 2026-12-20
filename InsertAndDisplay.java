import java.util.HashMap;
import java.util.Scanner;
public class InsertAndDisplay {
    public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        HashMap<Integer,String> hs = new HashMap<>();

        System.out.println("Enter the number of student: ");
        int n = sc.nextInt();
        for(int i = 0; i<n; i++){
            System.out.println("Enter the id: ");
            int id = sc.nextInt();

            System.out.println("enter the name: " );
            String name = sc.next();
           

            hs.put(id,name);

        }
         
         System.out.println(hs);
    }
    }
    