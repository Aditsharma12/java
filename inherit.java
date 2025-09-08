class good
{
    int name;
    int goal=45;
    void print()
    {
        System.out.println("Good boy" + goal);
    }
}

public class inherit extends good
{
    public static void main(String args[])
    {
        inherit s1=new inherit();
        s1.print();
    }
}
//java does not support multilevel inheritance because of ambiguity

//why java does not support multi level inheritance ?

