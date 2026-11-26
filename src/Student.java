import java.util.Arrays;

public class Student {
    String name;
    int[] marks;



    public Student(String name, int... marks) {
        this.name = name;
        this.marks = marks;
    }

    public Student(){

    }

    public Student(String name){
        this(name, null);
    }

    public String toString() {
        return name + " оценки: " + Arrays.toString(marks);
    }
}