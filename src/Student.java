import java.util.Arrays;

public class Student {
    String name;
    int[] marks;

    public Student(String name, int... marks) {
        for (int n : marks){
            if(n < 2 || n > 5) {
                throw new IllegalArgumentException("Оценка должна быть от 2 до 5");
            }
        }

        this.name = name;
        this.marks = Arrays.copyOf(marks, marks.length);
        }






    public Student(){
        this("Без имени", new int[0]);
    }

    public Student(String name){
        this(name, new int[0]);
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

    public String getMarks(){
        return "Оценки студента: " + Arrays.toString(marks);
    }

    public String toString() {
        return name + " оценки: " + Arrays.toString(marks);
    }
}