class Main{
    public static void main(String[] args){

        //1.2.1
//        Point point1 = new Point();
//        Point point2 = new Point();
//
//        point1.x = 1;
//        point1.y = 3;
//        point2.x = 23;
//        point2.y = 8;
//
//        StraightLine straightLine = new StraightLine();
//        //straightLine.firstCoord = point1;
//        //straightLine.lastCoord = point2;
//
//        Point point3 = new Point();
//        Point point4 = new Point();
//
//        point3.x = 5;
//        point3.y = 10;
//        point4.x = 25;
//        point4.y = 10;
//
//        StraightLine straightLine2 = new StraightLine();
//        //straightLine2.firstCoord = point3;
//        //straightLine2.lastCoord = point4;
//
//        StraightLine straightLine3 = new StraightLine();
//        //straightLine3.firstCoord = straightLine.firstCoord;
//        //straightLine3.lastCoord = straightLine2.lastCoord;
//
//        System.out.println("1 линия "+ straightLine);
//        System.out.println("2 линия "+ straightLine2);
//        System.out.println("3 линия "+ straightLine3);
//
//        point1.x = 10;
//        point4.x = 100;
//
//        System.out.println("1 линия "+ straightLine);
//        System.out.println("2 линия "+ straightLine2);
//        System.out.println("3 линия "+ straightLine3);
//
//        Point point5 = new Point();
//        point5.x = 190;
//        point5.y = 191;
//        //straightLine.firstCoord = point5;
//
//        System.out.println("1 линия "+ straightLine);
//        System.out.println("3 линия "+ straightLine3);

        //1.2.2

        Human hn1 = new Human("Клеопатра", 152);
        Human hn2 = new Human(new Name("Пушкин", "Александр", "Сергеевич"), 167);
        Human hn3 = new Human(new Name("Маяковский", "Владимир"), 167);

        System.out.println(hn1);
        System.out.println(hn2);
        System.out.println(hn3);

        //1.2.3
        Human h1 = new Human(new Name("Чудов", "Иван"));
        Human h2 = new Human(new Name("Чудов", "Петр"), 0, h1);
        Human h3 = new Human(new Name(null, "Борис"), 0, h2);

        System.out.println(h1);
        System.out.println(h2);
        System.out.println(h3);

        Human h11 = new Human(new Name("Чудов", "Иван"));
        Human h21 = new Human(new Name("Чудов", "Петр"), 0, h11);
        Human h31 = new Human(new Name(null, "Борис"), 0, h21);

        System.out.println(h11);
        System.out.println(h21);
        System.out.println(h31);

        //1.2.4
//        Department department = new Department();
//        department.name = "IT";
//
//        Employee emp1 = new Employee();
//        emp1.name = "Петров";
//        emp1.department = department;
//
//        Employee emp2 = new Employee();
//        emp2.name = "Козлов";
//        emp2.department = department;
//
//        Employee emp3 = new Employee();
//        emp3.name = "Сидоров";
//        emp3.department = department;
//
//        department.headName = emp2;
//        System.out.println(emp1);
//        System.out.println(emp2);
//        System.out.println(emp3);

        //1.3.1
        Student st1 = new Student();
        st1.name = "Вася";
        st1.marks = new int[]{3, 4, 5};
        System.out.println(st1);

        Student st2 = new Student();
        st2.name = "Петя";
        st2.marks = st1.marks;
        System.out.println(st2);

        st1.marks[0] = 5;
        System.out.println(st1);
        System.out.println(st2);

        Student st3 = new Student();
        st3.name = "Андрей";
        st3.marks = new int[st1.marks.length];

        for(int i = 0; st1.marks.length > i; i++){
            st3.marks[i] = st1.marks[i];
        }
        System.out.println(st3);

        //1.3.2
        LomanayaLine lomanayaLine = new LomanayaLine();
        Point lPoint1 = new Point();
        Point lPoint2 = new Point();
        Point lPoint3 = new Point();
        lPoint1.x = 1;
        lPoint1.y = 5;
        lPoint2.x = 2;
        lPoint2.y = 8;
        lPoint3.x = 5;
        lPoint3.y = 3;

        lomanayaLine.points = new Point[]{lPoint1, lPoint2, lPoint3};
        System.out.println("Ломаная линия 1 : " + lomanayaLine);

        LomanayaLine lomanayaLine2 = new LomanayaLine();
        Point lPoint4 = new Point();
        Point lPoint5 = new Point();
        lPoint4.x = 2;
        lPoint4.y = -5;
        lPoint4.x = 4;
        lPoint5.y = -8;

        lomanayaLine2.points = new Point[]{lPoint1, lPoint4, lPoint5, lPoint3};
        System.out.println("Ломаная линия 2 : " + lomanayaLine2);

        lPoint1.x = 55;
        lPoint1.y = 66;

        System.out.println("Ломаная линия 1 после сдвига : " + lomanayaLine);
        System.out.println("Ломаная линия 2 после сдвига : " + lomanayaLine2);


        //1.3.3 (ГОРОДА)
        City city1 = new City("A");
        City city2 = new City("F");
        City city3 = new City("B");
        City city4 = new City("C");
        City city5 = new City("D");
        City city6 = new City("E");

        Path path1 = new Path(1, city2);// F
        Path path2 = new Path(5, city3); //B
        Path path3 = new Path(6, city5); //D
        city1.pathes = new Path[]{path1, path2, path3}; //gorod A

        Path path4 = new Path(1, city3);
        Path path5 = new Path(2, city6);
        city2.pathes = new Path[]{path4, path5}; //gorod F

        Path path6 = new Path(5, city1); //A
        Path path8 = new Path(3, city4); //c
        city3.pathes = new Path[]{path6, path8}; //gorod B

        Path path9 = new Path(3, city3);
        Path path10 = new Path(4, city5);
        city4.pathes = new Path[]{path9, path10}; //gorod C

        Path path11 = new Path(4, city4); //C
        Path path12 = new Path(2, city6); //E
        Path path13 = new Path(6, city1); //A
        city5.pathes = new Path[]{path11, path12, path13}; //gorod D

        Path path14 = new Path(2, city2);
        city6.pathes = new Path[]{path14};


        System.out.println(city1);
        System.out.println(city2);
        System.out.println(city3);
        System.out.println(city4);
        System.out.println(city5);
        System.out.println(city6);

        //1.3.4
//        Department department2 = new Department();
//        department.name = "IT";
//
//        Employee emp21 = new Employee();
//        emp21.name = "Petrov";
//        emp21.department = department2;
//
//        Employee emp22 = new Employee();
//        emp22.name = "Kozlov";
//        emp22.department = department2;
//
//        Employee emp23 = new Employee();
//        emp23.name = "Sidorov";
//        emp23.department = department2;
//
//        department.headName = emp22;
//
//        department.empArr = new Employee[]{emp21, emp22, emp23};
//        System.out.println(emp21);
//        System.out.println(emp22);
//        System.out.println(emp23);
//        System.out.println(emp2.department);

        //1.4.1
        Point pnt = new Point(3, 5);
        Point pnt2 = new Point(25, 6);
        Point pnt3 = new Point(7, 8);

        //1.4.2
        StraightLine sL = new StraightLine(new Point(1, 3), new Point(23, 8));
        StraightLine sL2 = new StraightLine(new Point(5, 10), new Point(25, 10));
        //StraightLine sL3 = new StraightLine(sL.firstCoord, sL2.lastCoord);
        System.out.println(sL);
        System.out.println(sL2);
        //System.out.println(sL3);

        //1.4.3
        LomanayaLine lL = new LomanayaLine(pnt, pnt2, pnt3);
        System.out.println(lL);

        //1.4.4
        House house1 = new House(2);
        House house2 = new House(35);
        House house3 = new House(91);

        System.out.println(house1);
        System.out.println(house2);
        System.out.println(house3);

        //1.4.5
        Name n1 = new Name("Клеопатра");
        Name n2 = new Name("Александр", "Пушкин", "Сергеевич");
        Name n3 = new Name("Владимир", "Маяковский");
        Name n4 = new Name("Бонифатьевич", "Христофор");

        System.out.println(n1);
        System.out.println(n2);
        System.out.println(n3);
        System.out.println(n4);

        //1.4.6
        Human h22 = new Human("Лев");
        Human h23 = new Human(new Name("Пушкин Сергей"), h22);
        Human h24 = new Human("Александр", h23);

        System.out.println(h22);
        System.out.println(h23);
        System.out.println(h24);

        //1.4.7
        //Student st4 = new Student("Вася", 3, 4, 5);
       //Student st5 = new Student("Максим");

        //System.out.println(st4);
        //System.out.println(st5);

        //1.4.8
        City city12 = new City("A", path1, path2, path3);
        City city22 = new City("F", path4, path5);

        System.out.println(city12);
        System.out.println(city22);

        System.out.println("------------------Блок 1.5------------------");

        //1.5.1
        Pistol pistol = new Pistol(3);

        for (int i = 0; i < 5; i++) {
            pistol.TakeShot();
        }

        //1.5.2
        Cat cat = new Cat("Барсик");
        System.out.println(cat);
        cat.meow();
        cat.meow(3);

        //1.5.3
        StraightLine strL = new StraightLine(1,1,10,15);
        System.out.println(strL.pointDistance());

        //1.5.4
        System.out.println(h1.getName());
        System.out.println(h3.getSurname());

        //1.5.5
        Fraction fr = new Fraction(3,2);
        Fraction fr2 = new Fraction(4,2);
        Fraction fr3 = new Fraction(5,5);
        fr.sum(fr2);
        System.out.println(fr.sum(fr2));
        System.out.println(fr.minus(fr2));
        System.out.println(new Fraction(4, 4));
        System.out.println(fr.sum(fr2).div(fr3).minus(new Fraction(5)));

        //1.5.6
        Student st6 = new Student("Ваня", 3, 4, 5, 4);
        System.out.println("средняя оценка: " + st6.getAverageMarks() + " Является отличником: " + st6.getGrade());

        Student st7 = new Student("Petya", 5,5,5,5);
        System.out.println("средняя оценка: " + st7.getAverageMarks() + " Является отличником: " + st7.getGrade());
        //1.5.7
        lL = new LomanayaLine(new Point(1,5), new Point(2,8), new Point(5,3));
        System.out.println(lL);

        lL.addNewPoints(new Point(5,15), new Point(8,10));
        System.out.println("Add new point: " + lL);
        //1.5.8
        Square s1 = new Square(5,3, 23);
        LomanayaLine s1l1 = s1.getLomanaya();
        System.out.println(s1l1);

        s1l1.points[3].x = 15;
        s1l1.points[3].y = 25;
        System.out.println(s1l1);

        System.out.println("------------------Блок 1.6------------------");

        //1.6.1

        //House house4 = new House(0); //IllegalArgumentException: Количество этажей должно быть положительным
        //House house5 = new House(-1); //IllegalArgumentException: Количество этажей должно быть положительным

        House house6 = new House(10);
        System.out.println(house6);

        //1.6.2
        //Name name1 = new Name(""); //IllegalArgumentException: Имя не может быть пустым
        //Name name2 = new Name(" "); //IllegalArgumentException: Имя не может быть пустым
        Name name3 = new Name("Иван");

        System.out.println(name3);

        //1.6.3
        s1 = new Square(5,10, 4);
        System.out.println("Длина стороны: " + s1.getLengthSide());
        s1.setLengthSide(18);
        System.out.println("Длина стороны: " + s1.getLengthSide());

        //1.6.4
        fr = new Fraction(1,3);
        //fr.numerator = 2; //ошибка
        //fr2 = new Fraction(1, -3); //IllegalArgumentException: Знаменатель должен быть больше нуля
        System.out.println(fr);

        //1.6.5
        Pistol pistol2 = new Pistol(7);
        pistol2.reload(3);

        for (int i = 0; i < 5; i++){
            pistol2.TakeShot();
        }

        pistol2.reload(8);
        pistol2.TakeShot();
        pistol2.TakeShot();
        pistol2.unload();
        pistol2.TakeShot();

        //1.6.6
        Point testPoint = new Point(1, 2);
        Point testPoint2 = new Point(1, 2);

        StraightLine strLine = new StraightLine(testPoint, testPoint2);
        StraightLine strLine2 = new StraightLine(testPoint, testPoint2);

        System.out.println(strLine);
        System.out.println(strLine2);

        testPoint.x = 5;
        testPoint2.x = 6;

        System.out.println(strLine);
        strLine.setFirstCoord(100,90);
        System.out.println(strLine2);
        System.out.println(strLine);
        System.out.println(strLine.getFirstCoord());

        //1.6.7
        System.out.println(h2.getName());
        System.out.println(h2.getFather());

        //1.6.8
        Student student = new Student("Vasya",4,5); //IllegalArgumentException: Оценка должна быть от 2 до 5
        System.out.println(student.getMarks());
        //Student student2 = new Student("Ivan",1,6);

        //1.6.9
        City moscow = new City("Moscow");
        City saratov = new City("Saratov");
        City samara = new City("Samara");

        moscow.addPath(100, saratov);
        moscow.addPath(200, samara);
        System.out.println(moscow);

        moscow.addPath(150, saratov);
        System.out.println(moscow);

        moscow.removePath(saratov);
        System.out.println(moscow);

        //1.6.10
        Employee ivan = new Employee();
        ivan.name = "Иван";

        Employee petr = new Employee();
        petr.name = "Пётр";

        Department department = new Department("IT", ivan, petr);

        System.out.println(department);
        System.out.println(ivan);
        System.out.println(petr);

        System.out.println("------------------Блок 2.1------------------");
        //2.1.1
        //выполнено

        //2.1.2
        ClosedLomanayaLine cll = new ClosedLomanayaLine(new Point(1,2), new Point(2,5), new Point(6, 7));
        System.out.println(cll);
        System.out.println(cll.getLength());

        //2.1.3
        TwoWayCity moscow2 = new TwoWayCity("Москва");
        TwoWayCity kazan = new TwoWayCity("Казань");
        City samara2 = new City("Самара");

        moscow2.addPath(100, kazan);

        System.out.println(moscow2);
        System.out.println(kazan);

        moscow2.addPath(200, kazan);

        System.out.println(moscow2);
        System.out.println(kazan);

        moscow2.addPath(300, samara2);

        System.out.println(moscow2);
        System.out.println(samara2);
    }
}