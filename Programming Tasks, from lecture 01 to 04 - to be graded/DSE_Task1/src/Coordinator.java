import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;

public class Coordinator {
	public static void main(String[] args) {
		
		
		BlockingQueue<Integer> copyInput = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> printInput = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy2In = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy3In = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy5In = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy2Out = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy3Out = new LinkedBlockingQueue<Integer>();
		BlockingQueue<Integer> multBy5Out = new LinkedBlockingQueue<Integer>();
		
		try {
			copyInput.put(1);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		System.out.println("DSE TASK 1 Generating Hamming numbers \n");
		
		int hammingNumbersAmount = 20;
			
		Thread copy = new Thread(new Copy(copyInput, printInput, multBy2In, multBy3In, multBy5In, hammingNumbersAmount));
		copy.start();
		
		Thread print = new Thread(new Print(printInput));
		print.start();
		
		Thread multByTwo = new Thread(new MultByTwo(multBy2In, multBy2Out));
		multByTwo.start();
			
		Thread multByThree = new Thread(new MultByThree(multBy3In, multBy3Out));
		multByThree.start();
		
		Thread multByFive = new Thread(new MultByFive(multBy5In, multBy5Out));
		multByFive.start();
			
		Thread inMerge = new Thread(new InMerge(multBy2Out, multBy3Out, multBy5Out, copyInput));
		inMerge.start();
		
	}

}
