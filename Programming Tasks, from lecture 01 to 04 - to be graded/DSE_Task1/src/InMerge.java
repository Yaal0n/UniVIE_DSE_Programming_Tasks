import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;


public class InMerge extends BaseOperation {
	private BlockingQueue<Integer> output = new LinkedBlockingDeque<Integer>();
	private ArrayList<BlockingQueue<Integer>> input = new ArrayList<BlockingQueue<Integer>>(3);

	public InMerge(BlockingQueue<Integer> multBy2Out, BlockingQueue<Integer> multBy3Out, BlockingQueue<Integer> multBy5Out, BlockingQueue<Integer> copyInput) {
		input.add(multBy2Out);
		input.add(multBy3Out);
		input.add(multBy5Out);
		
		output = copyInput;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
//				System.out.println("InMerge running");
				ArrayList<Integer> sortedList = new ArrayList<Integer>();
				
				for(var merger:input) {
//					System.out.println("InMerge waiting");
					sortedList.add(merger.take());
				}
				
				Collections.sort(sortedList);

				for(int sortedNumber:sortedList) {
					output.put(sortedNumber);
//					System.out.println("Mergenumber sorted: " + sortedNumber);
				}
//				System.out.println("InMerge result " + input.element());
	
			}
						
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public int multByBase() {
		return 0;
	}


}
