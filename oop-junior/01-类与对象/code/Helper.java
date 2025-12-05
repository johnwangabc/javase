public class Helper {
    public static int sum(int a, int b) {
        return a + b;
    }
    public static void renamePerson(Person p, String name) {
        if(p == null) return;
        p.setName(name);
    }
}
