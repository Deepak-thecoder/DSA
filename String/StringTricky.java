package String;

public class StringTricky {
    static class A {
        public static void print() {
            System.out.println("A");
        }
    }
     static class B extends A {
        public static void print() {
            System.out.println("B");
        }
    }
    public static void main(String[] args) {
//        String s1 = "Hello";
//        String s2 =   s1.toUpperCase();
//          s2.replace("l","y");
//        System.out.println(s1);
//        System.out.println(s2);
        A a = new A();
        A b = new B();
        a.print();
        b.print();
    }
}
