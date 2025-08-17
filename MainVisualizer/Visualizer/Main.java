package Visualizer;
import javax.swing.SwingUtilities;
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Create the frame and store it in SortingVisualizer
            SortingVisualizer.frame = new VisualizerFrame();

            // Generate and draw the initial array of bars
            SortingVisualizer.resetArray();
        });
    }
}
