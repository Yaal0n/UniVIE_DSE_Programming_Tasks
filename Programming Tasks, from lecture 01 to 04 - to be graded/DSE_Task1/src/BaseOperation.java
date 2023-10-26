
public abstract class BaseOperation implements Runnable{
	public BaseOperation() {}
	
	@Override
	public abstract void run();

	public abstract int multByBase();
	
}
