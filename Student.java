class Student
{
    private String name;
    private int roll_no;

        public void setName(String n)
            {
                this.name = n;
            }
        public String getName()
            {
                return name;
            }
        public void setroll_no(int m)
            {
                this.roll_no = m;
            }
        public int getroll_no()
            {
                return roll_no;
            }
        public static void main (String[]args)
            {
                Student s1 = new Student();
                s1.setName("Ram");
                //s1.getName();
                System.out.println("Student Name = "+ s1.getName());
                s1.setroll_no(1);
                System.out.println("Student roll_no = "+ s1.getroll_no());
            }
}