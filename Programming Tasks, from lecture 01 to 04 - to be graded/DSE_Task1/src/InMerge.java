import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.Set;
import java.util.HashSet;


public class InMerge extends BaseOperation {
	private BlockingQueue<Integer> output = new LinkedBlockingDeque<Integer>();
	private BlockingQueue<Integer> input = new LinkedBlockingDeque<Integer>();
	private ArrayList<Integer> alreadyCalculated = new ArrayList<Integer>();

	public InMerge(BlockingQueue<Integer> mergeInput, BlockingQueue<Integer> copyInput) {
		input = mergeInput;
		output = copyInput;
	}

	@Override
	public void run() {
	    try {
	        while (Thread.currentThread().isAlive()) {
	            Set<Integer> distinctValues = new HashSet<>();

	            while (distinctValues.size() < 3) {
	                int nextValue = input.take();
	                if(!alreadyCalculated.contains(nextValue)) {
	                	distinctValues.add(nextValue);
	                	alreadyCalculated.add(nextValue);
	                }
	                
	            }

	            ArrayList<Integer> sortedList = new ArrayList<>(distinctValues);
	            Collections.sort(sortedList);

	            for (int sortedNumber : sortedList) {
	                output.put(sortedNumber);
	            }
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
