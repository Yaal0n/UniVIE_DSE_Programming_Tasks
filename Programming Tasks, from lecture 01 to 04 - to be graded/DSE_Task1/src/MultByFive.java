import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public class MultByFive extends BaseOperation{
	private BlockingQueue<Integer> input = new LinkedBlockingQueue<Integer>();
	private BlockingQueue<Integer> output = new LinkedBlockingQueue<Integer>();
	private final int baseFive = 5;


	public MultByFive(BlockingQueue<Integer> newInput, BlockingQueue<Integer> multBy5Out) {
		input = newInput;
		output = multBy5Out;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
				int result = multByBase();
				
				output.put(result);
//				System.out.println("MultByFive result: " + result);
//				System.out.println("MultBy5 running");	
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	@Override
	public int multByBase() {
		int result = 0;
		
		try {
			result = baseFive*input.take();	
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return result;
	}


}
