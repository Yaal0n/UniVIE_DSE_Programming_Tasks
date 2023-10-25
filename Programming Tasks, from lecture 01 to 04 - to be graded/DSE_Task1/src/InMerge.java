import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.Set;
import java.util.HashSet;


public class InMerge extends BaseOperation {
	private BlockingQueue<Integer> output = new LinkedBlockingDeque<Integer>();
//	private ArrayList<BlockingQueue<Integer>> input = new ArrayList<BlockingQueue<Integer>>(3);
	private BlockingQueue<Integer> input = new LinkedBlockingDeque<Integer>();

	public InMerge(BlockingQueue<Integer> mergeInput, BlockingQueue<Integer> copyInput) {
//		input.add(multBy2Out);
//		input.add(multBy3Out);
//		input.add(multBy5Out);
		input = mergeInput;
		output = copyInput;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
				ArrayList<Integer> sortedList = new ArrayList<Integer>();
				
				
				while(!hasThreeDistinctValues(sortedList)) {
					sortedList.add(input.take());
				}
				
				Collections.sort(sortedList);

				for(int sortedNumber:sortedList) {
					output.put(sortedNumber);
//					System.out.println("Mergenumber sorted: " + sortedNumber);
				}
			}
						
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private boolean hasThreeDistinctValues(ArrayList<Integer> sortedList) {
		if(sortedList.size() != 3) {
			return false;
		}
		
		ArrayList<Integer> distinctValues = new ArrayList<Integer>();
//		Set<Integer> distinctValueSet = new HashSet<Integer>();
		
		for(int multipliedValue:sortedList) {
			if(!distinctValues.contains(multipliedValue)) {
				distinctValues.add(multipliedValue);
			}
		}
		
		sortedList = distinctValues;
		
		return sortedList.size() == 3;
	}

	@Override
	public int multByBase() {
		return 0;
	}


}
