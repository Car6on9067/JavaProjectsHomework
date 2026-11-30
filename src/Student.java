import java.util.Arrays;

public class Student {
    String name;
    int[] marks;

    public Student(String name, int... marks) {
        this.name = name;
        this.marks = marks;
    }

    public Student(){
        this("Без имени", new int[]{0});
    }

    public Student(String name){
        this(name, new int[]{0});
    }

    public double getAverageMarks() {
        double averageMarks = 0;

        for (int i = 0; i < marks.length; i++){
            averageMarks += marks[i];
        }
        return averageMarks / marks.length;
    }

    public boolean getGrade(){
        boolean grade = true;

        if (marks.length != 0){
            for (int i : marks){
                grade = (i == 5)? true : false;
            }
        }
        return grade;
    }

    public String toString() {
        return name + " оценки: " + Arrays.toString(marks);
    }
}