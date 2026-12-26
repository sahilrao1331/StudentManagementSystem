package Practice;

import java.util.*;

public class ArrayListP {


public static void main(String[] args) {
    Collection<Integer> collection = new ArrayList<>();
    // Collection interface methods
    collection.add(1);
    collection.add(2);
    collection.add(4);
    collection.add(3);
    collection.add(4);

//    System.out.println(collection);

//    collection.remove(4);
//    System.out.println(collection);

//    System.out.println(collection.size());

//     System.out.println(collection.isEmpty());

//    System.out.println(collection.contains(1));
//    System.out.println(collection.contains(6));

    Collection<Integer> collection2 = new LinkedList<>(List.of(4,5,6));

//    System.out.println(collection.addAll(collection2));
//    System.out.println(collection);

//    System.out.println(collection.removeAll(collection2));
//    System.out.println(collection);

//    System.out.println(collection.containsAll(collection2));

//   int [] arr =(int []) collection.toArray();   this is wrong because java arrays are not covariant can not convert Object into int

//    Integer [] arr = collection.toArray(new Integer[0]);
//    for(int i: arr){
//        System.out.println(i);
//    }


//    System.out.println(collection.retainAll(collection2));
//    System.out.println(collection);

//    collection.clear();
//    System.out.println(collection);













//    Methods those are defined in the SequencedCollection interface
//    All the methods inside SequencedCollection are default because they were added later for backword compatibility

//    SequencedCollection<Integer> sequencedCollection = new ArrayList<Integer>();
//
//    sequencedCollection.addFirst(5);
//    sequencedCollection.addLast(6);
//    sequencedCollection.addAll(collection);
//    System.out.println(sequencedCollection);
//
//
//    System.out.println(sequencedCollection.getFirst());
//    System.out.println(sequencedCollection.getLast());
//    System.out.println(sequencedCollection);
//
//
//    System.out.println(sequencedCollection.removeFirst());
//    System.out.println(sequencedCollection.removeLast());
//    System.out.println(sequencedCollection);
//    System.out.println(sequencedCollection.reversed());










    // Methods those are in List interface

    List<Integer> list = new ArrayList<>(collection);
    System.out.println(list);
//    System.out.println(list.get(4));

//    System.out.println(list.set(2,6));
//    System.out.println(list);

//    list.add(1,2);
//    System.out.println(list);

//    list.remove(4);
//    list.remove(Integer.valueOf(4));   // If i call it with collection reference variable then this function will be invoked without passing the Object then casting will work

//    System.out.println(list.indexOf(4));
//    System.out.println(list.lastIndexOf(4));

//    ListIterator<Integer>  listIterator = list.listIterator();
//    for(Iterator<Integer> it1 =listIterator;it1.hasNext();){
//        System.out.println(it1.next());
//    }
//
//    for( Integer i : list )
//        System.out.println(i);
//
//    System.out.println(list);

    ArrayList<Integer> list2 = new ArrayList<>(collection2);

    System.out.println(list2);
    list2.ensureCapacity(66);
    System.out.println(list2);
    list2.trimToSize();



}

}
