package spring.ai.example;

public class ObjectTest {

    static class Person {
        public String name;
        public int age;

        public Person(String bigFather) {

            this.name = bigFather;
        }

        @Override
        public String toString() {
            return "Father{" +
                    "name='" + name + '\'' +
                    '}';
        }

    }
    static class Son implements Cloneable {
        int age;
        String name;
        Person father;
        public Son(String name,int age) {
            this.age=age;
            this.name = name;
        }
        public Son(String name,int age, Person father) {
            this.age=age;
            this.name = name;
            this.father = father;
        }
        @Override
        public String toString() {
            return "Son{" +
                    "age=" + age +
                    ", name='" + name + '\'' +
                    ", father=" + father +
                    '}';
        }
        @Override
        protected Son clone() throws CloneNotSupportedException {
            return (Son) super.clone();
        }
    public static void main(String[] args) throws CloneNotSupportedException {



//        Integer i1 = 33;
//        Integer i2 = 33;
//        System.out.println(i1 == i2);// 输出 true
//
//        Float i11 = 333f;
//        Float i22 = 333f;
//        System.out.println(i11.equals(i22));// 输出 false
//
//        Double i3 = 1.2;
//        Double i4 = 1.2;
//        System.out.println(i3 == i4);// 输出 false
//
//        Integer i1 = 40;
//        Integer i2 = Integer.valueOf(40);
//        System.out.println(i1==i2);


        try {
            System.out.println("Try to do something");
            throw new RuntimeException("RuntimeException");
        } catch (Exception e) {
            System.out.println("Catch Exception -> " + e.getMessage());
// 终⽌当前正在运⾏的Java虚拟机
            System.exit(1);
        } finally {
            System.out.println("Finally");
        }

    }

    }
}
