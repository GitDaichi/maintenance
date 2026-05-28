public class student {

    protected String name;
    protected int id;
    protected int age;

    public student(String name, int age, int id){
        this.name = name;
        this.age = age;
        this.id = id;
    }
    public void displayInfo(){
        System.out.println("Hi my name is " + name + " and I am " + age + "yrs old");
    }
    public void updateName(){

    }

    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public void setName(String name){
        this.name = name;
    }

}
