import java.util.Random;

public class CarQueue  {
	Object[] queue;
	int size;
	
	Random rand = new Random();
	public CarQueue() {
		this.queue = new Object[6];
		for(int i = 0; i < queue.length; i++) {
			queue[i] = rand.nextInt(4);
			size++;
		}
	}
	
	public void addToQueue(){
		class add implements Runnable{
			@Override
			public void run() {
				try {
					while(true) {
						for(int i = 0; i < queue.length; i++) {
							queue[i] = rand.nextInt(4);
						}
						Thread.sleep(1000);
						size = queue.length;
					}
				} catch (InterruptedException i) {	
				}
			}
		}
		Runnable r = new add();
		Thread t = new Thread(r);
		t.start();
	}
	
	public int deleteQueue() {
		if(size < 0 || queue[0] == null) {
			return 0;
		}
		int temp = (int) queue[0];
		for(int i = 0; i < size - 1 && queue[i] != null; i++) {
			queue[i] = queue[i + 1];
		}
		queue[size - 1] = null;
		size--;
		return temp;
	}
}
