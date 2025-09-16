package Inheritance;

public class B extends A {
public B() {
	this(10);
	System.out.println("const-B");
}
public B(String s) {
	System.out.println("const-String");
}
public B(int i) {
	System.out.println("const-int");
}
}
