public class employee
{

    String name;
    int id;
    float Sal;

    employee(String name,int id,float Sal )
    {
        this.name=name;
        this.id=id;
        this.Sal=Sal;
    }

    public static void main(String[] args) {
        employee e1=new employee("adit",89,1234);
        employee e2=new employee("Adarsh",67,2345);
        employee e3=new employee("good",45,5689);

        System.out.println(e1.name);
        System.out.println(e2.name);
        System.out.println(e3.name);
    }
}