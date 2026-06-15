public class Demo {
    public static void main(String[] args) {
        LinkedList<Student> ll = new LinkedList<>();
        System.out.println(ll.size());
        Student st1 = new Student("LMC", "1", 23, 10);
        ll.addHead(st1);
        System.out.println(ll.size());
        Student st2 = new Student("LMC2", "2", 23, 10);
        ll.addAfter(st2, st1);
        System.out.println(ll.size());
        Student st3 = new Student("LMC3", "3", 23, 10);
        ll.addLast(st3);
        System.out.println(ll.size());
        ll.delete(st1);
        System.out.println(ll.size());
        ll.traverse();
    }
}