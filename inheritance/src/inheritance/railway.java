package inheritance;

class railwaysystem {
	public void rail() {
		System.out.println("this is the rail system");
	}
}
class passenger extends railwaysystem{
	public void pass() {
		System.out.println("this is the passenger");
	}
}
class ticket extends railwaysystem{
	public void tick() {
		System.out.println("this is the ticket");
	}
}
class train extends railwaysystem{
	public void tra() {
		System.out.println("this is the train");
	}
}
public class railway{
	public static void main(String[] args) {
		railwaysystem r1= new railwaysystem();
		r1.rail();
		passenger p1 =new passenger();
		p1.pass();
		p1.rail();
		ticket t1= new ticket();
		t1.tick();
		t1.rail();
		train t2=new train();
		t2.tra();
		t2.rail();
	}
}
