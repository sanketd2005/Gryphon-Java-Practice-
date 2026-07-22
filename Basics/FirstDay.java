class Demo{
     int count = 1;
    public void show(){
        System.out.println("This is Recursive");
        count+=1;
        System.out.println(count);
        show();
    }
}
class FirstDay{
    
    public static void main(String args[]){
        System.out.print("Hello bhosadu, bhagya");
        Demo d = new Demo();
        d.show();
    }
}