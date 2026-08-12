package inheritance;
class Parent{
	int a,b;
	void display() {
		System.out.println("hey beb");
	}
}
class Child extends Parent{
	void cal() {
		super.a=10;
		super.b=20;
		int c = super.a+super.b;
		System.out.println(c);
	}
	
}
public class InheritanceExample {

	public static void main(String[] args) {
		Child ob = new Child();
		ob.cal();
	}

}
