import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public class MultByThree extends BaseOperation{
	private BlockingQueue<Integer> input = new LinkedBlockingQueue<Integer>();
	private BlockingQueue<Integer> output = new LinkedBlockingQueue<Integer>();
	
	private final int baseThree = 3;

	public MultByThree(BlockingQueue<Integer> newInput, BlockingQueue<Integer> multBy3Out) {
		input = newInput;
		output = multBy3Out;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
				int result = multByBase();
				
				output.put(result);	
//				System.out.println("MultByThree result: " + result);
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
			result = baseThree*input.take();	
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}




}
