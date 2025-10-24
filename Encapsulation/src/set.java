public class set {
    private int age ;
    private String Name ;
    public int getAge(){
        return age;

    }
    public String getName(){
        return Name ;
    }
    public void setAge(int a){
        age=a;
    }
    public void setName(String n){
        Name=n;

    }
}
class    demo
{
    public static void main(String[] args)
    {
        set obj=new set();
        obj.setName("haseeb");
        obj.setAge(21);
        System.out.println(obj.getAge()  +":"+    obj.getName());
    }


}