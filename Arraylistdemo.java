import java.util.ArrayList;
import java.util.Iterator;
public class Arraylistdemo {
    public static void main(String[] args) {
        ArrayList<String> a1 = new ArrayList<String>();
        a1.add("hi");
        a1.add("hello");
        a1.add("sravs");
        a1.add("anitha");
        a1.add("sindhu");
        a1.add(3,"bhavya");
        System.out.println("list is :"+a1);
        a1.remove("sindhu");
        a1.remove(1);
        System.out.println("list is updated:"+a1);
        System.out.println("size of list is "+a1.size());
        Iterator<String> it = a1.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
    }
    
}
