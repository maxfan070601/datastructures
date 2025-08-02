import objectdraw.*;
import java.awt.*;

public interface Shootable {
    public double getX();
    public double getY();
    public double getW();
    public double getH();
    
    // Additional methods related to shooting or other behaviors could be added here
    public void kill(FilledRect ShotRect);
    public boolean isAlive();
//    public VisibleImage getImage();

    
}
