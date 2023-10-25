import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.ArrayList;

public class Print extends BaseOperation{
	private BlockingQueue<Integer> input = new LinkedBlockingQueue<Integer>();
	private ArrayList<Integer> alreadyPrinted = new ArrayList<Integer>();

	public Print(BlockingQueue<Integer> newInput) {
		this.input = newInput;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
				int numberToPrint = input.take();
				
				
				if(!alreadyPrinted.contains(numberToPrint)) {
					System.out.println(numberToPrint);	
				}
				
				alreadyPrinted.add(numberToPrint);
			}
				
//			System.out.println("Print running");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public int multByBase() {
		// TODO Auto-generated method stub
		return 0;
	}


}
