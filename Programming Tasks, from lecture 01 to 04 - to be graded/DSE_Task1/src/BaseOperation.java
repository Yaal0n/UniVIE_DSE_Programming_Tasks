import java.util.Queue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public abstract class BaseOperation implements Runnable{
	

	/*
	protected BlockingQueue<Integer> printInput = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> copyInput = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> copyOutput = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> multBy2Input= new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> multBy2Output = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> multBy3Input = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> multBy3Output = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> multBy5Input = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> multBy5Output = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> inMergeInput = new LinkedBlockingDeque<Integer>();
	protected BlockingQueue<Integer> inMergeOutput = new LinkedBlockingDeque<Integer>();
*/

	
	public BaseOperation() {}
	
	@Override
	public abstract void run();

	public abstract int multByBase();
	
}
