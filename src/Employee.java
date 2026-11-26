public class Employee {
    String name;
    String post;
    Department department;

    @Override
    public String toString(){
        if (department != null && department.headName != null  && department.headName.name != null && name == department.headName.name){
            return name + " начальник " + department.name + " отдела";
        }
        if (department != null && department.name != null){
            return name + " работает в отделе " + department.name + ", начальник которого " + department.headName.name;
        }
        return name;
    }
}
