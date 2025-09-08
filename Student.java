class Student
{
    int roll_no;
    String sName;
    int aMarks[]=new int[20];

    void mCalcMarks()
    {
        System.out.println("Students marks");
    }

    public static void main(String[] args) {
        Student st1=new Student();
        st1.roll_no=1234;
        st1.sName="Adit";

        Student st2=new Student();
        st2.roll_no=5678;
        st2.sName="good";
        
        System.out.println(st1.roll_no);
        System.out.println(st2.sName);
    }
}