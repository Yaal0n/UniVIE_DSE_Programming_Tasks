package exceptions;

public class MethodNotFoundException extends Exception {
	
	public MethodNotFoundException() {
		super("Method with given methodname does not exist!");
	}	

}
