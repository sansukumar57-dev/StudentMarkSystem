package OOps.Array;

public class Teacher implements TeacherInterface {
    private  Student student;
    private int sum;
    public Teacher(){

    }
    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public int calculateTotal(){
        int sum=0;
        for (int i = 0; i<5; i++) {
           sum= student.getMarks()[i];
           return sum;
        }
        return sum;
    }
    public int calculateAverage(){
        int total=calculateTotal()/5;
        return total;
    }
    public void findHighest(){
        while(true){

        }
    }
    public void findLowest(){

    }

public void isPassed(){

    if(getStudent().getMarks()[0]>=35){
            System.out.println("Status: PASSED");
        }

        else{
            System.out.println("Status: FAILED");
        }
}


}
