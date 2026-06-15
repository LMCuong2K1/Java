public class LinkedList<T> {
    private Node<T> head;

    public LinkedList() {
        this.head = null;
    }

    public void traverse() {
        Node<T> temp = this.head;
        while (temp != null) {
            System.out.println(temp.getData());
            temp = temp.getNext();
        }
    }
    public Node<T> getHead(){
        return this.head;
    }

    public boolean addHead(T data) {
        Node<T> newNode = new Node<T>(data, this.head);
        this.head = newNode;
        return true;
    }

    public boolean addLast(T data) {
        Node<T> newNode = new Node<T>(data, null);
        Node<T> temp = this.head;
        if (temp == null) {
            addHead(data);
        }
        while (temp != null) {
            if (temp.getNext() == null) {
                temp.setNext(newNode);
                return true;
            }
            temp = temp.getNext();
        }
        return false;
    }

    public boolean addAfter(T data, T key) {
        if (isEmpty()) {
            return false;
        }
        Node<T> newNode = new Node<>(data, null);
        Node<T> temp = this.head;
        while (temp.getData() != null) {
            if (temp.getData().equals(key)) {
                newNode.setNext(temp.getNext());
                temp.setNext(newNode);
                return true;
            }
            if (temp.getNext() == null) {
                return false;
            }
            temp = temp.getNext();
        }
        return false;
    }

    public boolean delete(T key) {
        if (isEmpty()) {
            return false;
        }
        Node<T> temp = this.head;
        if (this.head.getData().equals(key)) {
            this.head = head.getNext();
            return true;
        }
        while (temp != null && temp.getData() != null) {
            if (temp.getNext() == null) {
                return false;
            }
            if (temp.getNext().getData().equals(key)) {
                temp.setNext(temp.getNext().getNext());
                return true;
            }
            temp = temp.getNext();
        }
        return false;

    }

    public boolean isEmpty() {
        return head == null;
    }

    public int size() {
        int size = 0;
        if (this.head == null) {
            return size;
        }
        Node<T> temp = this.head;
        while (temp != null) {
            size++;
            temp = temp.getNext();
        }
        return size;
    }
    public boolean findItem(T item){
        Node<T> temp = this.head;
        while(temp!=null){
            if(temp.getData().equals(item)){
                return true;
            }
            temp = temp.getNext();
        }
        return false;
    }
}
