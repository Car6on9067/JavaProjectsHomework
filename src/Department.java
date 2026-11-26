public class Department {
    String name;
    Employee headName;
    Employee[] empArr;

    public String toString(){
        String s = "сотрудники работающие в " + name + " отделе: ";

        for(Employee emp : empArr){
            s+= emp.name + " ";
        }

        return s;
    }

}
