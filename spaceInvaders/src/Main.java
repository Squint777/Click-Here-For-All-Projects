

import java.awt.Dimension;

import javax.swing.JFrame;

public class Main {
    public static void main(String[] args){
        int gridSize = 32;
        int gridH = 16;
        int gridV = 16;
        JFrame frame = new JFrame("Space Invaders");
        frame.setDefaultCloseOperation(1);
        SpaceInvaders spaceInvaders = new SpaceInvaders();
        frame.add(spaceInvaders);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
  
    }
}
