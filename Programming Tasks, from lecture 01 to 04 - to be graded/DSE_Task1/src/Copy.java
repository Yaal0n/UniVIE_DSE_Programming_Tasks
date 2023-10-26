import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Copy extends BaseOperation{
	private BlockingQueue<Integer> input = new LinkedBlockingQueue<Integer>();
	private ArrayList<BlockingQueue<Integer>> outputs = new ArrayList<BlockingQueue<Integer>>(4);
	private int numberAmount = 0;
	private int numberToCopy = 0;
	private int counter = 0;
	
	public Copy(BlockingQueue<Integer> newInput, BlockingQueue<Integer> firstOutput, BlockingQueue<Integer> secondOutput, BlockingQueue<Integer> thirdOutput, BlockingQueue<Integer> fourthOutput, int newAmount) {
		input = newInput;
		
		outputs.add(firstOutput);
		outputs.add(secondOutput);
		outputs.add(thirdOutput);
		outputs.add(fourthOutput);
		
		numberAmount = newAmount;
	}
	

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive() && counter < numberAmount) {
				numberToCopy = input.take();

				for(var copy:outputs) {

					copy.put(numberToCopy);
				}

				counter++;
			}
			Thread.currentThread().interrupt();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	@Override
	public int multByBase() {
		return 0;
	}
	
}
