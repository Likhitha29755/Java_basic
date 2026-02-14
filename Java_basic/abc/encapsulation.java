package abc;
class Bank{
	
    private String name;
    private int accNo;

      
      public void setName(String name){
          this.name=name;
      }
       public String getName(){
           return name;
      }
      
      public void setAccNo(int accNo){
          this.accNo=accNo;
      }
      public int getAccNo(){
          return accNo;
      }
      
}
public class encapsulation{
    public static void main(String[] Bank){
        Bank b=new Bank();
        b.setName("Nikhil");
        b.setAccNo(124);
        System.out.println(b.getName()+" "+b.getAccNo());
    }
}