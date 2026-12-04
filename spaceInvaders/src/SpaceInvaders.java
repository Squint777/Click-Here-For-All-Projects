import javax.swing.ImageIcon;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Rectangle;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.Timer;

public class SpaceInvaders extends JPanel implements ActionListener, KeyListener {
    Timer gameLoop;
    Image shipImage;
    Image alienImage;
    Image alienImageYellow;
    Image alienImageCyan;
    Image alienImageMagenta;
    int gridSize = 32;
    int gridH = 16;
    int gridV = 16;
    ArrayList<Entity> aliens = new ArrayList<>();
    ArrayList<Entity> bullets = new ArrayList<>();
    Entity ship;

    class Entity {
        int posX;
        int posY;
        int velocity = 0;
        Image image;
        Rectangle rectangle = new Rectangle(2, 8);
        char direction;
        boolean moving;
        Entity(int posX, int posY, Image image) {
            this.posX = posX;
            this.posY = posY;
            this.image = image;
        }

        Entity(int posX, int posY) {
            this.posX = posX;
            this.posY = posY;
            this.rectangle = new Rectangle(4, 8);

        }

        void move() {
            switch (this.direction) {
                case ('L') -> posX -= velocity;
                case ('R') -> posX += velocity;
                case ('U') -> posY -= velocity;
                case ('D') -> posY += velocity;
            }
            if (this.posX - this.velocity <= 0) {
                moving = false;
            }
            if (this.posX + (2 * gridSize) + this.velocity >= gridSize * gridH) {
                moving = false;
            }

        }

    }

    SpaceInvaders() {

        this.setPreferredSize(new Dimension(gridSize * gridH, gridSize * gridV));
        this.setBackground(new Color(0, 2, 21));
        this.addKeyListener(this);
        this.setFocusable(true);
        shipImage = new ImageIcon(getClass().getResource("ship.png")).getImage();
        alienImage = new ImageIcon(getClass().getResource("alien.png")).getImage();
        alienImageYellow = new ImageIcon(getClass().getResource("alien-yellow.png")).getImage();
        alienImageCyan = new ImageIcon(getClass().getResource("alien-cyan.png")).getImage();
        alienImageMagenta = new ImageIcon(getClass().getResource("alien-magenta.png")).getImage();
        load();
        ship.velocity = 6;

        gameLoop = new Timer(1000 / 60, this);
        gameLoop.start();
    }

    public void load() {
        ship = new Entity(((gridH / 2) - 1) * gridSize, (gridV - 2) * gridSize, shipImage);
        for (int column = 1; column < 14; column += 2) {
            for (int row = 1; row < 4; row++) {
                aliens.add(new Entity(column * gridSize, row * gridSize, alienImage));
            }
        }
    }

    public boolean collision(Entity a, Entity b) {
        int aWidth = 64;
        int aHeight = 32;
        int bWidth = 4;
        int bHeight = 8;

        return a.posX +5 < b.posX + bWidth &&
                a.posX + aWidth -5 > b.posX &&
                a.posY < b.posY + bHeight &&
                a.posY + aHeight > b.posY;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(ship.image, ship.posX, ship.posY, 64, 32, null);
        for (Entity alien : aliens) {
            g.drawImage(alien.image, alien.posX, alien.posY, 64, 32, null);
        }
        g.setColor(Color.YELLOW);
        for (Entity bullet : bullets) {
            g.fillRect(bullet.posX, bullet.posY, 4, 8);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (ship.moving) {
            ship.move();
        }
        for (int indexBullet = 0; indexBullet< bullets.size(); indexBullet++) {
            Entity bullet = bullets.get(indexBullet);
            
            for (int indexALien = 0; indexALien < aliens.size(); indexALien++) {
                Entity alien = aliens.get(indexALien);
                if (collision(alien, bullet)) {
                    bullets.remove(bullet);
                    aliens.remove(alien);

                }
                
            }
            bullet.move();
        }

        repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_A) {
            if (ship.posX - ship.velocity > 0) {
                ship.direction = 'L';
                ship.moving = true;
            }
        } else if (e.getKeyCode() == KeyEvent.VK_D) {
            if (ship.posX + (2 * gridSize) + ship.velocity < gridSize * gridH) {
                ship.direction = 'R';
                ship.moving = true;
            }
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_A && ship.direction != 'R') {
            ship.moving = false;
        } else if (e.getKeyCode() == KeyEvent.VK_D && ship.direction != 'L') {
            ship.moving = false;
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            Entity bullet = new Entity(ship.posX + 31, ship.posY);
            bullet.velocity = 11;
            bullet.direction = 'U';
            bullet.moving = true;
            bullets.add(bullet);
        }

    }

}
