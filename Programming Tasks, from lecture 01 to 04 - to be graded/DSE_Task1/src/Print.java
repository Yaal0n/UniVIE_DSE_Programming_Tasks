import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;


public class Print extends BaseOperation{
	private BlockingQueue<Integer> input = new LinkedBlockingQueue<Integer>();
	

	public Print(BlockingQueue<Integer> newInput) {
		this.input = newInput;
	}

	@Override
	public void run() {
		try {
			while(Thread.currentThread().isAlive()) {
				System.out.println(input.take());	
			}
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
