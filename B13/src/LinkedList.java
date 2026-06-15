import java.util.InputMismatchException;

public class LinkedList<T> {
    private Node<T> head;
    public LinkedList(){
        this.head=null;
    }

    //Duyệt từng phần tử
    public void traverse(){
        Node<T> tmp = head;
        while(tmp!=null){
            System.out.println(tmp.getData());
            tmp=tmp.getNext();
        }
    }
    public void addHead(T item){
        Node<T> newNode = new Node<>(this.head,item);
        this.head = newNode;
    }
    public void addLast(T item){
        if(this.head==null){
            addHead(item);
        }
        Node<T> newNode = new Node<>(null,item);
        Node<T> temp=head;
        while(temp.getNext()!=null){
            temp=temp.getNext();
        }
        temp.setNext(newNode);
    }

    public void insertAfter(T key, T toInsert){
        Node<T> newNode  = new Node<>(null,toInsert);
        Node<T> temp = this.head;
        while(temp!=null&&!temp.getData().equals(key)){
        temp=temp.getNext();
        }
        if(temp==null){
            throw new InputMismatchException("Không tìm thấy Node cần tìm!");
        }
        else{
            if(temp.getNext()!=null){
            newNode.setNext(temp.getNext());
            temp.setNext(newNode);
            }
            else{
                temp.setNext(newNode);
            }
        }
    }
    public void delete(T key){
        boolean canDeleted = false;
        if(head==null){
            canDeleted=true;
        }
        Node<T> temp = this.head;
            if(temp.getData().equals(key)){
                head= temp.getNext();
                canDeleted=true;
            }
        while(temp.getNext()!=null) {
            if (temp.getNext().getData().equals(key)) {
                temp.setNext(temp.getNext().getNext());
                canDeleted=true;
            }
            temp = temp.getNext();
        }
        System.out.println(canDeleted?"Xóa thành công!":"Xóa thất bại!");
    }



}
