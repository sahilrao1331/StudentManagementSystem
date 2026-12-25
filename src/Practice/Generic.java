package Practice;

import java.util.ArrayList;
import java.util.List;

public class Generic {


    public static void main(String[] args) {
        Sum a= new Sum(5);
        Sum b= new Sum("string");

        int sum =(int) a.sumResult;
        String string = (String) b.sumResult;
        // this below line will give runtime exception thats the reason why we use generic
       // String string = (String) a.sumResult;

        System.out.println(sum);
        System.out.println(string);


        GenericSum<Integer> a2= new GenericSum<Integer>(5);
        GenericSum<String> b2= new GenericSum<String>("string");


        // below we do not have to manually typecast anything  and if we store string2
        // in int data type variable it will give compilation error so we will never end up with runtime exception
        int  sum2 = a2.sumResult;
        String string2 = b2.sumResult;

        System.out.println(sum2);
        System.out.println(string2);


        GenericSum<Animal> animal = new GenericSum<>(new Animal());
        GenericSum<Dog> obj = new GenericSum<>(new Dog());
        //  Can not store child class GenericSum into parent referenced GenericSum
        //  GenericSum<Animal> animal2 = obj;

        GenericSum<? extends Animal> animal2 = obj;
        System.out.println(animal2.sumResult);
        //animal2.sumResult= new Cat();



    }

    public static class Sum {
        public Object sumResult;

        public Sum(Object a) {
            this.sumResult = a;
        }
    }

    public static class GenericSum <T>{
        public T sumResult;

        public GenericSum(T a) {
            this.sumResult = a;
        }





    }

    public static class Animal{
        void eat(){
            System.out.println("Animal eat");
        }
        void sleep(){
            System.out.println("Animal sleep");
        }
    }
    public static class Dog extends Animal{
        void bark(){
            System.out.println("Dog bark");
        }
    }
    public static class Cat extends Animal{
        void meow(){
            System.out.println("Cat meow");
        }
    }
}





// 1. Java generics are invariant. Even if Dog extends Animal,
//    GenericSum<Dog> is NOT a subtype of GenericSum<Animal>.

// 2. Why? Because allowing this assignment could break type safety:
//
//    GenericSum<Dog> dogObj = new GenericSum<>(new Dog());
//    GenericSum<Animal> animalObj = dogObj; // Not allowed
//    animalObj.sumResult = new Cat();       // Would violate Dog's type safety
//
// 3. Both references pointing to the same object is the problem.
//    Through animalObj, we could insert a Cat into an object
//    that was originally designed to hold only Dog.
//
// 4. Creating a new GenericSum<Animal> with a Cat is perfectly valid:
//
//    GenericSum<Animal> obj = new GenericSum<>(new Cat());
//
//    There is no type-safety issue because the object is designed
//    to hold any Animal or its subclasses.
//
// 5. Wildcards solve the problem of accepting different generic types
//    without violating the original object's type restrictions.
//
// 6. Unbounded wildcard (?) means the generic type is completely unknown:
//
//    GenericSum<?> obj;
//
//    It can reference GenericSum<Dog>, GenericSum<Cat>,
//    GenericSum<String>, etc.
//
// 7. Bounded wildcard (? extends Animal) restricts the unknown type
//    to Animal or its subclasses:
//
//    GenericSum<? extends Animal> obj;
//
// 8. Why use extends if we cannot update?
//    Because it gives us useful type information while reading.
//    We can safely read the result as Animal instead of Object.
//
// 9. With GenericSum<?>, we can read the result only as Object.
//    With GenericSum<? extends Animal>, we can read it as Animal
//    and access Animal methods without casting.
//
// 10. Why can't we update using ? extends Animal?
//     Because Java doesn't know the exact subtype.
//     It could be Dog, Cat, or another Animal subclass.
//     Inserting any specific Animal could violate type safety.
//     Assigning null is allowed.
//
// 11. Core distinction:
//     ?                  -> Any unknown type.
//     ? extends Animal   -> Unknown type that is Animal or a child.
//     ? super Dog        -> Unknown type that is Dog or a parent.
//
// 12. Remember:
//     Bounded wildcards provide flexibility while preserving type safety.
//     ? extends is mainly useful when reading values (Producer).
//     ? super is mainly useful when inserting values (Consumer).