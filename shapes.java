  abstract class shapes {

    abstract void area();
    
}
class Circle extends shapes{
    double r = 5;
    void area()
    {
        System.out.println(3.14*r*r);
    }
}
class Rectangle extends shapes{
    int l = 10;
    int b = 80;
    void area()
    {
        System.out.println(l*b);
    }

        
    
}
