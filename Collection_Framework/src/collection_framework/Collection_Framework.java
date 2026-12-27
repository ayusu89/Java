
package collection_framework;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;
import java.util.LinkedHashSet;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;


public class Collection_Framework 
{
    

   
    public static void main(String[] args)
    {
         List<String> list = new ArrayList<>();
        list.add("A");
        list.add("A");

        Set<String> set = new LinkedHashSet<>();
        set.add("A");
        set.add("A");

        Queue<String> queue = new LinkedList<>();
        queue.add("A");
        queue.add("B");

        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Ram");

        System.out.println(list);
        System.out.println(set);
        System.out.println(queue.poll());
        System.out.println(map.get(1));
        
    }
    
}
