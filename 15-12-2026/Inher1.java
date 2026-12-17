
class person{
    String name = "Arjun";
}
class student extends person{
    void display(){
        System.out.println("Student name is: " + name);
    }
}

class Main{
    public static void main(String[] args) {
        student neww = new student();
        neww.display();
    }
}