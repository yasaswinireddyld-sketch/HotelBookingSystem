class Customer
{
    private int Customerid;
    private String Name;
    private String phno;
    private String Email;
    Customer(int Customerid,String Name,String phno,String Email)
    {
        this.Customerid=Customerid;
        this.Name=Name;
        this.phno=phno;
        this.Email=Email;
    }
    public int getCustomerid()
    {
        return Customerid;
    }
    public String getName()
    {
        return Name;
    }
    public String getphno()
    {
        return phno;
    }
    public String getEmail()
    {
        return Email;
    }
    public void setCustomerName(String Name)
    {
        this.Name = Name;
    }
    public void setPhoneNumber(String phno) 
    {
        this.phno = phno;
    }
    public void setEmail(String Email) 
    {
        this.Email = Email;
    }
    public void displayCustomerDetails() 
    {

        System.out.println("\n===== CUSTOMER DETAILS =====");
        System.out.println("Customer ID: " + Customerid);
        System.out.println("Customer Name: " + Name);
        System.out.println("Phone Number: " + phno);
        System.out.println("Email: " + Email);
    }

}