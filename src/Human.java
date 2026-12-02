class Human{
    Name name;
    int height;
    private final Human father;

    Human(Name name, int height, Human father){
        this.name = name;
        this.height = height;
        this.father = father;
    }

    Human(Name name, int height){
        this(name, height, null);
    }

    Human(String name, int height){
        this(new Name(name), height, null);
    }

    Human(String name){
        this(new Name(name), 0, null);
    }

    Human(String name, Human father){
        this(new Name(name), 0, father);
    }

    Human(Name name){
        this(name, 0, null);
    }

    Human(Name name, Human father){
        this(name, 0, father);
    }

    Human(String name, String father){
        this(new Name(name), 0, new Human(father));
    }

    Human(Name name, Name father){
        this(name, 0, new Human(father));
    }

    public String getNameString(){
        return name.name;
    }

    public String getSurname() {
        if (name.surname != null) {
            return name.surname;
        } else if (father != null && father.name != null && father.name.surname != null) {
            return father.name.surname;
        }
        return "";
    }

    public String getPatronymic(){
        if (name.patronymic != null){
            return  name.patronymic;
        }
        return "";
    }

    public Human getFather() {
        return father;
    }

    public Name getName(){
        return name;
    }

    public String toString(){

        String result = "";
        if (name.surname == null && father != null && father.name != null && father.name.surname != null){
            result += father.name.surname + " ";
        }
        else if (name.surname != null){
            result += name.surname  + " ";
        }

        result += name.name;

        if(name.patronymic == null && father != null && father.name != null && father.name.name != null ){
            result += " " + father.name.name + "ович";
        }
        else if (name.patronymic != null){
            result += name.patronymic + " ";
        }

        if (height != 0){
            result += " ростом " + height;
        }

        if (father !=  null){
            result += ", отец: " + father.name;
        }

        return result;
    }
}