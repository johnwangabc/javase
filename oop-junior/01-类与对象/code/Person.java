public class Person {
    private int age;
    private String name;
    private String sex;

    public Person(int age, String name, String sex) {
        this(age, name);
        this.sex = sex;
    }

    public Person(int age, String name) {
        this.age = age;
        this.name = name;
        this.sex = "unknown";
    }

    // 工厂方法：在保留必填构造前提下，提供一个带默认值的便捷创建方式
    public static Person withDefaults() {
        return new Person(0, "anonymous", "unknown");
    }

    @Override
    public String toString() {
        return "age:" + age + " name:" + name + " sex:" + sex;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setName(String name, String prefix) {
        this.name = prefix + "-" + name;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }
}
