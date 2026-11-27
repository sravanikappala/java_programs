abstract  class Employeee {
    abstract  void calculatesalary();     
}
class FullTimeEmploye extends Employeee{
    int salary;
    FullTimeEmploye(int salary){
        this.salary = salary;
    }
    void calculatesalary(){
        ////int salary = 500;
        System.out.println("amount is "+ salary);
    }
}
class PartTimeEmploye extends Employeee {
    void calculatesalary(){
        int hr = 2;
        int rate = 2;
        System.out.println(hr*rate);
    }
}

