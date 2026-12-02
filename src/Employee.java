public class Employee {
    String name;
    String post;
    Department department;

    public Employee(Employee employee) {
        if (employee != null) {
            this.name = employee.name;
            this.post = employee.post;
            this.department = employee.department;
        }
    }

    public Employee() {
    }

    @Override
    public String toString(){
        if (department != null && department.getHeadName() != null  && department.getHeadName().name != null && name == department.getHeadName().name){
            return name + " начальник " + department.name + " отдела";
        }
        if (department != null && department.name != null){
            return name + " работает в отделе " + department.name + ", начальник которого " + department.getHeadName().name;
        }
        return name;
    }
}
