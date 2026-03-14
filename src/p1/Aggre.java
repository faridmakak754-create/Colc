package p1;
class OS
{
	String type;
	int size;
	public OS(String type, int size) {
	
		this.type = type;
		this.size = size;	
	}
	public String getType() {
		return type;
	}
	public int getSize() {
		return size;
	}
	
}

class Charger
{
	String brand;
	float voltage;
	public Charger(String brand, float voltage) 
	{
		super();
		this.brand = brand;
		this.voltage = voltage;
	}
	public String getBrand() 
	{
		return brand;
	}
	public float getVoltage() 
	{
		return voltage;
	}
}

class Mobile
{
	OS os=new OS("Android",1024);
	
	public void hasA(Charger c)
	{
		System.out.println(c.getBrand());
		System.out.println(c.getVoltage());
		
	}
}

public class Aggre 
{
	public static void main(String[] args) 
	{
		Mobile m=new Mobile();
		Charger c=new Charger("Nokia",5.5f);
		
		m.hasA(c);
		System.out.println(m.os.getType());
		System.out.println(m.os.getSize());
	}
}