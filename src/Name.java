
public class Name{
    String surname;
    String name;
    String patronymic;

    Name(String surname, String name){
        this(surname, name, null);
    }

    Name(String name){
        this(null, name, null);
    }

    Name(String surname, String name, String patronymic){
        this.surname = surname;
        this.name = name;
        this.patronymic = patronymic;
    }

    public String toString(){
        String result = "";

        if (surname != null){
            result += " " + surname;
        }

        if (name != null){
            result += " " + name;
        }

        if (patronymic != null){
            result += " " + patronymic;
        }
        return result.trim();
    }

}