import objectdraw.*;
public class Timer extends ActiveObject {
	private Text display;
	private long timeElapsed;
	private long lastMeasuredTime;
	private long currentTime;
	private boolean running;
	
	public Timer(int x, int y, DrawingCanvas canvas) {
		timeElapsed = 0;
		display = new Text(timeElapsed, x, y, canvas);
		display.setFontSize(36);
		display.move(display.getWidth()/-2, -display.getHeight());
		start();
	}
	
	public void toggle() {
		running = !running;
		
	}
	
	public void run() {
		lastMeasuredTime = System.currentTimeMillis();
		while (true) {
			if(running) {
				long currentTime = System.currentTimeMillis();
				timeElapsed += currentTime - lastMeasuredTime;
				lastMeasuredTime = currentTime;
				display.setText(timeElapsed/1000.);
			}
			pause(100);
		}
	}
}
