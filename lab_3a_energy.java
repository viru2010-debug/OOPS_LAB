import static java.lang.System.*;

abstract class energysrc
{
    int src_id;
    String src_name;
    double energy_generated;
    energysrc(int src_id, String src_name, double energy_generated)
    {
        this.src_id = src_id;
        this.src_name = src_name;
        this.energy_generated = energy_generated;
    }

    abstract double calcefficiency();

    void display()
    {
        out.println("ID: "+src_id+ "| Name: "+src_name+"| Energy Generated: "+energy_generated);
        out.println("Efficiency: " + calcefficiency()+"%");
    }
    
}

class solarenergy extends energysrc
{
    solarenergy(int id, String name, double energy)
    {
        super (id,name,energy);
    }
    double calcefficiency()
    {
        return (energy_generated/5000)*100;
    }
}

class windenergy extends energysrc
{
    windenergy(int id, String name, double energy)
    {
        super(id,name,energy);
    }
    double calcefficiency()
    {
        return (energy_generated/8000)*100;
    }
}

class energy
{
    public static void main(String ar[])
    {
        out.println("Virupaksh | 1BM26CS487-T \n");
        
        energysrc e; 
        e = new solarenergy(1,"Solar energy",4000);
        e.display();
        e = new windenergy(1,"Wind energy",6000);
        e.display();


    }
}
