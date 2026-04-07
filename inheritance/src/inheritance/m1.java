package inheritance;
class telecomservice {
	public void telecom() {
		System.out.println("this is telecom service");
	}
}	
class jio extends telecomservice{
	public void jios() {
		System.out.println("this is jio service");
	}	
}
public class m1{
	public static void main(String[] args) {
		jio j1= new jio();
		j1.jios();
		j1.telecom();
	}
}

