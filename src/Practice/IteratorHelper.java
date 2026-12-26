package Practice;

import java.lang.Iterable;
import java.util.Iterator;

public class IteratorHelper implements Iterable<String> {
    private String[] names;
    int length=0;
    public IteratorHelper(int size) {
        names= new String[size];
    }
    public void add(String name) {
        names[length++]=name;
    }
    public Iterator<String> iterator()
    {
        return new Iterator<String>() {
            int i=0;
            @Override
            public boolean hasNext() {
                return i<names.length;
            }
            @Override
            public String next() {
                return names[i++];
            }
        };
    }
    public static void main(String[] args) {
        IteratorHelper iteratorHelper = new IteratorHelper(5);
        iteratorHelper.add("A");
        iteratorHelper.add("B");
        iteratorHelper.add("C");
        iteratorHelper.add("D");
        iteratorHelper.add("E");

        Iterator<String> it= iteratorHelper.iterator();

        while (it.hasNext()) {
            System.out.println(it.next());
        }

        for(String name:iteratorHelper)
        {
            System.out.println(name);
        }

    }
}
