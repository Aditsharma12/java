class Test
{
    int x = 10;

    int sum(int x)
    {
        return x+10;
    }

    int sum(int x,int y)
    {
        return x+y;
    }

    String sum(String S,String s1)
    {
        return S + " " +s1;
    }


    public static void main(String[] args) {
        Test t1=new Test();
        int n=t1.sum(10);
        String k=t1.sum("good", "boy");
        System.out.println(n   + k);
    }
}

//modifiers are keywords : access modifier are  private,public, protected ,default