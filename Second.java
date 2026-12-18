import java.util.*;
public class Second{
    public static void main(String[] args){

        ArrayList<Integer> list = new ArrayList();

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size: ");
        int size = sc.nextInt();
        System.out.println("enter the elements: ");

        for(int i=0; i<=size; i++){
         int elements = sc.nextInt();
         list.add(elements);
        }

        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int n : list){
            if(n > largest){
               second = largest;
               largest = n; 
            } else if(n > second && n!=largest){
                second = n;
            }
        }
        if(second == Integer.MIN_VALUE){
            System.out.println("Second largest element is not found");
        }
        else {
            System.out.println("Second element : " + second);
        }
    }
    
}