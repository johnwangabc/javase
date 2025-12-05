public class Main {
    public static void main(String[] args) {
        //t1
        Person p1 = Person.withDefaults();
        System.out.println(p1.toString());

        Person p2 = new Person(24, "john", "☹️");
        System.out.println(p2.toString());

        //t2
        Person p = null;
        if(p != null) {
            System.out.println(p.name);
        }
        //t3
        int sum = Helper.sum(1, 2);
        System.out.println(sum);
        Helper.renamePerson(p1, "john");
        System.out.println(p1.toString());

        //t4
        p2.setName("mario");
        System.out.println(p2.toString());
        p2.setName("mario", "🔥");
        System.out.println(p2.toString());

        Person p3 = new Person(11, "dog");
        System.out.println(p3.toString());
        Person p4 = new Person(11, "dog", "nono");
        System.out.println(p4.toString());

        //t5
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();
        System.out.println(Counter.getCount());

        //t6: 必填构造，无法无参 new；使用必填参数或工厂方法提供默认值
        Person required = new Person(18, "required");
        System.out.println(required.toString());
        Person defaultPerson = Person.withDefaults();
        System.out.println(defaultPerson.toString());
    }
}
