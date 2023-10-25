import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public class MultByTwo extends BaseOperation{
	private BlockingQueue<Integer> input = new LinkedBlockingQueue<Integer>();
	private BlockingQueue<Integer> output = new LinkedBlockingQueue<Integer>();
	
	private final int baseTwo = 2;

	public MultByTwo(BlockingQueue<Integer> newInput, BlockingQueue<Integer> multBy2Out) {
		input = newInput;
		output = multBy2Out;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
				int result = multByBase();
				
				output.put(result);	
//				System.out.println("MultByTwo result: " + result);
//				System.out.println("MultBy3 running");	
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int multByBase() {
		int result = 0;
		
		try {
			result = baseTwo*input.take();	
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}

}
