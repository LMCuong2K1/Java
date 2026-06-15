public class Test {
    public static void main(String[] args) {
        LinkedList<String> ll = new LinkedList<>();
    ll.addHead("DSA");
    ll.addHead("Bla Bla Bla");
    ll.addHead("Cau truc du lieu");
    ll.addLast("Bla");
    ll.insertAfter("DSA","Bla 2");
    ll.traverse();
    ll.delete("DS");
    ll.traverse();
    }
}
