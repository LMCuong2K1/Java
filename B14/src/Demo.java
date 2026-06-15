public class Demo {
    public static void main(String[] args) {
        StudentMS studentList = new StudentMS();
        Student st1 = new Student("LMC","1",23,10);
        Student st2 = new Student("LMC2","2",23,10);
        Student st3 = new Student("LMC3","3",23,10);
        Student st4 = new Student("LMC4","4",23,10);
        Student st5 = new Student("LMC5","5",23,10);
        studentList.addStudent(st1);
        studentList.addStudent(st5);
        studentList.addStudent(st3);
        studentList.addStudent(st2);
        studentList.addStudent(st4);
        studentList.printAllStudent();
        if(studentList.findStudent(st4)){
            System.out.println("Tìm ra rồi");
        }
        else{
            System.out.println("Timf chwua ra");
        }
    }
}