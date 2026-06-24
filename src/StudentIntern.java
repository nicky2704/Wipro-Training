class Student {
    int htno;
    String name;
    int salary;
    void setHTNo (int n) {
        htno = n;
    }
    void setName (String s) {
        name = s;
    }
    void setSalary (int sl) {
        salary = sl;
    }
    void getStudentDetails() {
        System.out.println(name + " salary is " +salary);
    }
}
public class StudentIntern {
    public static void main(String[] args) {
        Student st = new Student();
        st.setHTNo(56);
        st.setName("Nick");
        st.setSalary(73000);
        st.getStudentDetails();
    }
}
