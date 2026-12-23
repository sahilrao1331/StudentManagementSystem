package Enums;

interface Printable {
    default void show(){
        System.out.println("Printing default constructor");
    }
    void print();
}

public enum PracticeDirectionEnum implements Printable {
    North(1){
        public int currentLocation(int a){
            return a;
        }
       public void print()
        {
            System.out.println("This is a North");
        }

        @Override
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    },
    South(2){
        public int currentLocation(int a){
            return -a;
        }
        public void print()
        {
            System.out.println("This is a South");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    },
    East(3){
        public int currentLocation(int a){
            return a;
        }
        public void print()
        {
            System.out.println("This is a East");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    },
    West(4){
        public int currentLocation(int a){
            return -a;
        }
        public void print()
        {
            System.out.println("This is a West");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    };

    public final int field;

    private PracticeDirectionEnum(int field) {
        this.field=field;
    }
    public abstract int currentLocation(int a);
    public void show()
    {
        System.out.println("This is a default field");
    }
}




// what will be implemented internally
/*
public abstract class PracticeDirectionEnum extends  Enum<PracticeDirectionEnum> implements Printable
{
    public static final PracticeDirectionEnum North = new PracticeDirectionEnum("North",0,1){
     public int currentLocation(int a){
            return a;
        }
      public void print()
        {
            System.out.println("This is a North");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }

    };
    public static final PracticeDirectionEnum South = new PracticeDirectionEnum("south",1,2){
     public int currentLocation(int a){
            return -a;
        }
        public void print()
        {
            System.out.println("This is a South");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    };
    public static final PracticeDirectionEnum East = new PracticeDirectionEnum("east",2,3){
     public int currentLocation(int a){
            return a;
        }
        public void print()
        {
            System.out.println("This is a East");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    };
    public static final PracticeDirectionEnum West = new PracticeDirectionEnum("west",3,4){
     public int currentLocation(int a){
            return -a;
        }
     public void print()
        {
            System.out.println("This is a West");
        }
        public void show() {
            System.out.println("This is a "+ super.name()+" and field is" + field);
        }
    };
    public final int field;
    public abstract int currentLocation(int a);

    private PracticeDirectionEnum(String name, int ordinal, int field){
        super(name,ordinal);
        this.field = field;
    }

}



1. We can implement abstract method
2. we can overide the default method as well
2. we can implement interface as well one or more than one but can not extend class becuase it already extend Enum Class
3. We can create a nested Enum as well enum inside enum
4. Enum can contain nested classes and enums
5. We can use Enum with switch expressions
6. Built-in enum methods
        Method	                  Purpose

        values()          	      Returns all enum constants in declaration order
        "valueOf(""ACTIVE"")"	  Returns the matching enum constant
        name()                    Returns the exact declared name
        ordinal()	              Returns the zero-based position
        toString()	              Returns the string representation
        compareTo()	              Compares declaration positions
        getDeclaringClass()	      Returns the enum's declaring class

 */