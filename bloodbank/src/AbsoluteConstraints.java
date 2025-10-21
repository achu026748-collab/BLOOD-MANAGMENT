import java.awt.Rectangle;

/**
 * A helper class to replace NetBeans AbsoluteConstraints
 */
public class AbsoluteConstraints extends Rectangle {
    public AbsoluteConstraints(int x, int y, int width, int height) {
        super(x, y, width, height);
    }
    
    public AbsoluteConstraints(int x, int y) {
        super(x, y, -1, -1);
    }
}