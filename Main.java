import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class Main {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1, 2, 3, 2, 1, 1, 4);

        Map<Integer, Integer> map = new HashMap<>();

        for(int num : list) {

            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        System.out.println(map);
    }
}