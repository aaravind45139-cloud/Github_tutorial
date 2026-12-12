class Bank{
    public String ac;
    private int password;
    protected String email;

    public void setPassword(int password){
        this.password = password;
    }
    public int getPassword(){
        return this.password;
    }
}
public class Encapsulation {
    public static void main(String[] args) {
        Bank b1 = new Bank();
        b1.ac ="Aravind";
        b1.email = "aaravind45139@gmail.com";
        b1.setPassword(34567);
        System.out.println(b1.getPassword());
    }
}
