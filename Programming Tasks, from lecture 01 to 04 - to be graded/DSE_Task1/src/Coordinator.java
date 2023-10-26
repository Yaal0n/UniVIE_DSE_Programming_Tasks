import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;

public class Coordinator {
	public static void main(String[] args) {
		
		ExecutorService executor = Executors.newFixedThreadPool(6);
		
		BlockingQueue<Integer> copyInput = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> printInput = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy2In = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy3In = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy5In = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> mergeInput = new LinkedBlockingQueue<Integer>();

		try {
			copyInput.put(1);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("DSE TASK 1 Generating Hamming numbers \n");
		
		int hammingNumbersAmount = 20;
		
		Runnable copy = new Copy(copyInput, printInput, multBy2In, multBy3In, multBy5In, hammingNumbersAmount);
		Runnable print = new Print(printInput);
		Runnable multbyTwo= new MultByTwo(multBy2In, mergeInput);
		Runnable multByThree = new MultByThree(multBy3In, mergeInput);
		Runnable multByFive = new MultByFive(multBy5In, mergeInput);
		Runnable inMerge = new InMerge(mergeInput, copyInput);
		
		executor.submit(copy);
		executor.submit(print);
		executor.submit(multbyTwo);
		executor.submit(multByThree);
		executor.submit(multByFive);
		executor.submit(inMerge);
		
		executor.shutdown();
	}

}
