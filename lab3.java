 class Account{
    private int balance;
    protected int accountNumber;
    Account(int balance,int accountNumber){
        this.balance=balance;
        this.accountNumber=accountNumber;
    }
}
class saving_Account extends Account{
    private String Account_holder_name;
    saving_Account(int balance,int accountNumber,String Account_holder_name){
        super(balance,accountNumber);
        this.Account_holder_name=Account_holder_name;
    }

    public  void diplay(){
        System.out.println("Balance is is:"+balance);
        System.out.println("acccount No is :"+accountNumber);
        System.out.println("Holder name is :"+Account_holder_name);
    }

}
public class inheritannce3 {
    public static void main(String[] args) {
       saving_Account obj=new saving_Account(45000,12345,"Alex");
       obj.diplay();

    }
}
class  shape{
    void draw(){
        System.out.println("This is shape");
    }
}

class  circle extends shape{
    void draw(){
        System.out.println("This is circle");
    }
}
class  rectangle extends  shape{
    void draw(){
        System.out.println("This is Rectangle");
    }
}

class  triangle extends  shape{
    void draw(){
        System.out.println("This is shape");
    }
}

public class inheritan1 {
    public static void main(String[] args) {
        circle obj1=new circle();
        rectangle obj2=new rectangle();
        triangle obj3=new triangle();
        obj1.draw();
        obj2.draw();
        obj3.draw();
    }
}
class student{
    String name;
    int roll;
    student(String name,int roll){
        this.name=name;
        this.roll=roll;
    }
}

class CSE_student extends student{
    double cgpa;
    CSE_student(String name,int roll,double cgpa){
        super(name,roll);
        this.cgpa=cgpa;
    }

    public  void diplay(){
        System.out.println("Name is:"+name);
        System.out.println("Roll is :"+roll);
        System.out.println("CGPA is :"+cgpa);
    }
}
public class inheritance {
    public static void main(String[] args) {
        CSE_student obj=new CSE_student("hello world",100,3.99);
        obj.diplay();


    }
}


