package p1;

 class Shirt{ // aggregation part
	 int size;
	 String colour;
	 public Shirt(int size, String colour) {
		this.size = size;
		this.colour = colour;
	 }
	 public int getSize() {
		 return size;
	 }
	 public String getColour() {
		 return colour;
	 }  
 }
 
 class Blood{ // composition part
	 String colour;
	 String group;
	 public Blood(String colour, String group) {
		this.colour = colour;
		this.group = group;
	 }
	 public String getColour() {
		 return colour;
	 }
	 public String getGroup() {
		 return group;
	 }
 }

  class Student{ // main, composition part asi object create tougani
	  Blood b=new Blood("red","B+");
	  public void dress(Shirt s)
	  {
		 System.out.println(s.getColour());
		 System.out.println(s.getSize());
	  }
}
  
public class Composition 
{
	public static void main(String[] args) 
	{
		Student s= new Student();
		System.out.println(s.b.getColour());
		System.out.println(s.b.getGroup());
		
	
		Shirt sh= new Shirt(12,"green");
	s.dress(sh);
		
		
	}
}