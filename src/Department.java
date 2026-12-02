import java.util.Arrays;

public class Department {
    String name;
    private Employee headName;
    Employee[] empArr;

    public Department(String name, Employee headName, Employee... empArr) {
        this.name = name;
        this.headName = headName;

        if (empArr == null) {
            this.empArr = new Employee[0];
        }
        else {
            this.empArr = Arrays.copyOf(empArr, empArr.length);
        }

        if (headName != null) {
            headName.department = this;

            boolean found = false;

            for (Employee emp : this.empArr) {
                if (emp == headName) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                this.empArr = Arrays.copyOf(this.empArr, this.empArr.length + 1);
                this.empArr[this.empArr.length - 1] = headName;
            }
        }

        for (Employee emp : this.empArr) {
            if (emp != null) {
                emp.department = this;
            }
        }
    }

    public Department(String name, Employee headName) {
        this.name = name;
        this.headName = headName;
        this.empArr = new Employee[0];
    }

    public Employee getHeadName() {
        if (headName == null) {
            return null;
        }
        return new Employee(headName);
    }

    public String toString(){
        String s = "сотрудники работающие в " + name + " отделе: ";

        for(Employee emp : empArr){
            s+= emp.name + " ";
        }

        return s;
    }

}
