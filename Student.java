package OOps.Array;

public class Student implements StudentInterface{
//     Student has an *array of marks* (5 subjects)
    private String name;
    int[] marks=new int[5];
    public Student (String name){
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public int[] getMarks() {
        return marks;
    }

    public void setMarks(int[] marks) {
        this.marks = marks;
    }
    public void displayMarks(){
        System.out.print("Marks: ");
        System.out.print("[");
        for (int i = 0; i < 5; i++) {
            System.out.print(marks[i]+",");
        }
        System.out.print("]");
        System.out.println();
    }


}
