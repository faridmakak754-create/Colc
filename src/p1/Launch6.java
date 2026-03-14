package p1;

 class Encap {

	private String name;
	private String address;
	
	public Encap(String name, String address) { //parameter
		//setter
		this.name=name;   //shadowing
		this.address=address;	
	}
	
	public String getName() { //getter
		return name;
	}
	
	public String getAddress() {
		return address;
	}
		
}
 
public class Launch6{
	public static void main(String[]args) {
		Encap e=new Encap("Ricky","Imphal");//argument		
		System.out.println(e.getName());
		System.out.println(e.getAddress());
	}
}


