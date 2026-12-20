import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
public class FHashmap{
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> al = new ArrayList();

        System.out.println("Enter the size: ");
        int n = sc.nextInt();

        System.out.println("Enter the elements: ");
        for(int i = 0; i<n; i++){
            al.add(sc.nextInt());
        }

        HashMap<Integer,Integer> hs = new HashMap();
        for(int x: al){
            hs.put(x, hs.getOrDefault(x,0) + 1);
        }
        System.out.println(hs);

    }}
    
