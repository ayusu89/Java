
package uniquelist;
import java.util.Set;
import java.util.LinkedHashSet;
public class Uniquelist
{
    public static void main(String[] args) 
    {
  


        Set<String> names = new LinkedHashSet<>();

        names.add("Ram");
        names.add("Sita");
        names.add("Hari");
        names.add("Ram");          // duplicate, ignored

        System.out.println("List: " + names);

        names.remove("Sita");
        names.add("Gita");

        System.out.println("Updated: " + names);
        System.out.println("Size: " + names.size());
    }
}
      