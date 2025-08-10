import java.util.Scanner;
abstract class Person{
    private String name;

    public Person(String name) {
        this.name = name;
    }

    void setName(String name){
        this.name = name;
    }

    String getName(){
        return this.name;
    }

    abstract boolean isOutstanding();

    void display(){
        System.out.println("Name : " + this.name);
    }
}

class Student extends Person{
    private double cGpa;

    public Student(double cGpa,String name) {
        super(name);
        this.cGpa = cGpa;
    }

    @Override
    boolean isOutstanding(){
        if(this.cGpa > 3.5){
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    void display(){
        super.display();
        System.out.println("CGPA : " + this.cGpa);
    }
}

class Professor extends Person{
    private int numPublications;

    public Professor(int numPublications, String name) {
        super(name);
        this.numPublications = numPublications;
    }

    void setPublications(int num){
        this.numPublications = num;
    }

    int getPublications(){
        return this.numPublications;
    }

    @Override
    boolean isOutstanding(){
        if(this.numPublications > 50){
            return true;
        }
        else{
            return false;
        }
    }

    @Override
    void display(){
        super.display();

        System.out.println("Number Of Publications : " + this.numPublications);
    }
}

public class GradedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Student Details : ");
        System.out.println("Enter Name : ");
        String name = sc.nextLine();

        System.out.println("Enter Cgpa : ");
        double gpa = sc.nextDouble();

        sc.nextLine();

        Student s1 = new Student(gpa, name);

        System.out.println("Professor details : ");

        System.out.println("Enter Name : ");
        name = sc.nextLine();

        System.out.println("Enter Number Of Publications : ");
        int publications = sc.nextInt();

        Professor p1 = new Professor(publications, name);

        Person [] persons = new Person[2];

        persons[0] = s1;

        persons[1] = p1;

        persons[0].display();
        System.out.println("The Student is Outstanding : " + persons[0].isOutstanding());

        persons[1].display();
        System.out.println("The Professor is Outstanding : " + persons[1].isOutstanding());

    }
}
