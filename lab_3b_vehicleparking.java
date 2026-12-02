import static java.lang.System.*;
interface parkingcharge
{
    double charge();
    void display();
}

class vehicleparking
{
    String vehicle_no;
    String vehicle_type;
    int parkinghrs;

    vehicleparking(String vehicle_no, String vehicle_type, int parkinghrs)
    {
        this.vehicle_no = vehicle_no;
        this.vehicle_type = vehicle_type;
        this.parkinghrs = parkinghrs;
    }
}

class twowheeler extends vehicleparking implements parkingcharge
{
    twowheeler(String no, int hrs)
    {
        super(no,"Two Wheeler",hrs);
    }
    public double charge()
    {
        if(parkinghrs <= 2)
        {
            return parkinghrs*20;
        }
        return 2 * 20 + (parkinghrs - 2) * 10;
    }

    public void display()
    {
        out.println("Vehicle Number: " +vehicle_no+"| Type: " +vehicle_type+"| Hours: "+parkinghrs);
        out.println("Total Charges: " + charge());
    }
}

class fourwheeler extends vehicleparking implements parkingcharge
{
    fourwheeler(String no, int hrs)
    {
        super(no,"Four Wheeler",hrs);
    }
    public double charge()
    {
        if(parkinghrs <= 2)
        {
            return parkinghrs*50;
        }
        return 2 * 50 + (parkinghrs - 2) * 30;
    }

    public void display()
    {
        out.println("Vehicle Number: " +vehicle_no+"| Type: " +vehicle_type+"| Hours: "+parkinghrs);
        out.println("Total Charges: " + charge());
    }

}

class vehicle 
{
    public static void main (String ar[])
    {
        out.println("Virupaksh | 1BM26CS487-T \n");
        parkingcharge p;

        p = new twowheeler ("KA63CH9403",5);
        p.display();

        p =  new fourwheeler ("KA63ED8276",6);
        p.display();
    }
}