public class StudentMS {
    private LinkedList<Student> list;

    public StudentMS(){
        this.list = new LinkedList<>();
    }

    public void addStudent(Student student){
        this.list.addLast(student);
    }

    public void printAllStudent(){
        this.list.traverse();
    }
    public boolean findStudent(Student student){
        return this.list.findItem(student);
    }

    public boolean updateStudent(Student student){
        Node<Student> temp = list.getHead();
        while(temp!=null){
            Student st = temp.getData();
            if(st.getId().equals(student.getId())){
                st.setAge(student.getAge());
                st.setFullName(student.getFullName());
                st.setGPA(student.getGPA());
                return true;
            }
                temp=temp.getNext();
        }
        return false;
    }
    public boolean remove(Student student){
        return this.list.delete(student);
    }

    public int countStudent(String fullName){
        int count =0;
        Node<Student> temp = list.getHead();
        while(temp!=null){
            Student st = temp.getData();
            if(st.getFullName().equals(fullName)){
                count+=1;
            }
                temp=temp.getNext();
        }
        return count;
    }

}
