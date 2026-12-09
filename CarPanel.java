import java.awt.Graphics;
import java.awt.Graphics2D;
import javax.swing.JComponent;

/**
   This component draws two car shapes.
*/
@SuppressWarnings("serial")
public class CarPanel extends JComponent
{  
	private Car car1;
	private int x,y, delay;
	private CarQueue carQueue;
	private int direction;
	
	CarPanel(int x1, int y1, int d, CarQueue queue)
	{
		delay = d;
        x=x1;
        y=y1;
        car1 = new Car(x, y, this);
        carQueue = queue;
	}
	public void startAnimation()
	   {
	      class AnimationRunnable implements Runnable
	      {
	         public void run()
	         {
	            try
	            {
	               for(int i = 0; i < 15; i++)
	               {
	            	   direction = carQueue.deleteQueue();
	            	   if(direction == 0) {
	            		   if(y - 15 < 0) {
	            			   y = y + 15;
	            		   }else {
	            			   y = y - 15;
	            		   }
	            		  
	            	   } else if(direction == 1) {
	            		   
	            		   if(y + 15 > getHeight()) {
	            			   y = y - 15;
	            		   } else {
	            			   y = y + 15;
	            		   }
	            		   
	            	   } else if(direction == 2) {
	            		   
	            		   if(x + 15 > getWidth()) {
	            			   x = x - 15; 
	            		   } else {
	            			   x = x + 15;
	            		   }
	            		   
	            	   } else if(direction == 3) {
	            		   if(x -15 < 0) {
	            			   x = x + 15;
	            		   } else {
	            			   x = x -15;
	            		   }
	            		   
	            	   }
	            	   repaint();
	            	   Thread.sleep(delay*1000);
	               }
	            }
	            catch (InterruptedException exception)
	            {
	            	
	            }
	            finally
	            {
	            	
	            }
	         }
	      }
	      
	      Runnable r = new AnimationRunnable();
	      Thread t = new Thread(r);
	      t.start();
	   }
	
   public void paintComponent(Graphics g)
   {  
      Graphics2D g2 = (Graphics2D) g;

      car1.draw(g2,x,y);    
   }
}