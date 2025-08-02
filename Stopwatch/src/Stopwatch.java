import objectdraw.*;

public class Stopwatch extends WindowController {
	
	private Timer timer;
	public void begin() {
		timer = new Timer(250, 350, canvas);
	}
	
	public static void main(String[] args) {
		Stopwatch w = new Stopwatch();
		w.startController(500, 700);
	}
	
	public void onMouseClick(Location l) {
		timer.toggle();
	}
}
