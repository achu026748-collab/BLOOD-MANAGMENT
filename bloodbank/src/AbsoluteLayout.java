import java.awt.*;
import javax.swing.JComponent;

/**
 * A simple absolute positioning layout manager to replace NetBeans AbsoluteLayout
 */
public class AbsoluteLayout implements LayoutManager2 {
    public void addLayoutComponent(Component comp, Object constraints) {
        if (constraints instanceof Rectangle) {
            Rectangle rect = (Rectangle) constraints;
            comp.setBounds(rect);
        }
    }

    public void addLayoutComponent(String name, Component comp) {}
    public void removeLayoutComponent(Component comp) {}
    
    public float getLayoutAlignmentX(Container target) {
        return 0.0f;
    }
    
    public float getLayoutAlignmentY(Container target) {
        return 0.0f;
    }
    
    public void invalidateLayout(Container target) {}

    public Dimension maximumLayoutSize(Container target) {
        return new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE);
    }

    public Dimension preferredLayoutSize(Container parent) {
        int maxWidth = 0;
        int maxHeight = 0;
        for (Component c : parent.getComponents()) {
            Rectangle bounds = c.getBounds();
            maxWidth = Math.max(maxWidth, bounds.x + bounds.width);
            maxHeight = Math.max(maxHeight, bounds.y + bounds.height);
        }
        return new Dimension(maxWidth, maxHeight);
    }

    public Dimension minimumLayoutSize(Container parent) {
        return preferredLayoutSize(parent);
    }

    public void layoutContainer(Container parent) {
        // Components maintain their absolute positions
    }
}