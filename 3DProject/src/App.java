import java.awt.Dimension;

import javax.swing.JFrame;

public class App {
    public static void main(String[] args) throws Exception {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setPreferredSize(new Dimension(1000,1000));
        frame.setLocationRelativeTo(null);
        frame.add(new CubeRenderer());
        frame.pack();
        frame.show();

    }
}
