import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.HashSet;
import java.util.Random;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;


class PacMan extends JPanel implements ActionListener, KeyListener{

    class Block {
        int velocityX;
        int previousX;
        int velocityY;
        int previousY;
        char direction;
        char previousDirection;
        int height = 32;
        int width = 32;
        int x;
        int y;
        int startX = x;
        int startY = y;
        Image image;
        Block(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;      
        }
        Block(Image image, int x, int y, int width, int height){
            this.image = image;
            this.height = height;
            this.width = width;
            this.x = x;
            this.y = y;
        }
        void setDirection(char d){
            if(d =='U'){
                this.direction = 'U';
            }
            else if(d == 'D'){
                this.direction = 'D';
            }              
            else if(d == 'R'){
                this.direction = 'R';
            }               
            else if (d == 'L'){
                this.direction = 'L';

            }    
            this.setVelocity();
        }
        void setDirection(int d){       
        if(d == 0){
            this.direction = 'U';
            pacman.image = pacmanUpImage;
        }
        else if(d == 1){
            this.direction = 'D';
            pacman.image = pacmanDownImage;
        }              
        else if(d == 2){
            this.direction = 'R';
            pacman.image = pacmanRightImage;
        }               
        else if (d == 3){
            this.direction = 'L';
            pacman.image = pacmanLeftImage;

        }    
        this.setVelocity();
        }
    
        void setVelocity(){
                switch(this.direction){
                    case 'U':this.velocityX =  0;
                            this.velocityY = -height/4;
                            break;

                    case 'D':this.velocityX =  0;
                            this.velocityY = height/4;      
                            break;
                    case 'R':this.velocityX =  width/4;
                            this.velocityY = 0; 
                            break;
                    case 'L':this.velocityX =  -width/4;
                            this.velocityY = 0; 
                            break;
                }
        } 
    }
    public static void main(String[] args){
        int pixelsPerBlock = 32;
        int heightInBlocks = 21;
        int widthInBlocks = 19;
        int heightInPixels = heightInBlocks * pixelsPerBlock;
        int widthInPixels = widthInBlocks * pixelsPerBlock;

        JFrame frame = new JFrame("Game");
        frame.setSize(widthInPixels, heightInPixels);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        PacMan pacman = new PacMan();
        frame.add(pacman); 
        frame.pack();
        frame.setVisible(true);
              
    }
    Timer gameLoop;
    int pixelsPerBlock = 32;
    int heightInBlocks = 21;
    int widthInBlocks = 19;
    int heightInPixels = heightInBlocks * pixelsPerBlock;
    int widthInPixels = widthInBlocks * pixelsPerBlock;
    Image pacmanRightImage;
    Image pacmanLeftImage;
    Image pacmanDownImage;
    Image pacmanUpImage;
    Image redGhostImage;
    Image blueGhostImage;
    Image orangeGhostImage;
    Image pinkGhostImage;
    Image wallImage;
    HashSet<Block> walls = new HashSet<>();
    HashSet<Block> ghosts = new HashSet<>();
    HashSet<Block> food = new HashSet<>();
    Block pacman;
    String[] map = {
        "XXXXXXXXXXXXXXXXXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X                 X",
        "X XX X XXXXX X XX X",
        "X    X       X    X",
        "XXXX XXXX XXXX XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXrXX X XXXX",
        "X       bpo       X",
        "XXXX X XXXXX X XXXX",
        "OOOX X       X XOOO",
        "XXXX X XXXXX X XXXX",
        "X        X        X",
        "X XX XXX X XXX XX X",
        "X  X     P     X  X",
        "XX X X XXXXX X X XX",
        "X    X   X   X    X",
        "X XXXXXX X XXXXXX X",
        "X                 X",
        "XXXXXXXXXXXXXXXXXXX"
    };



    public PacMan() {
        this.setPreferredSize(new Dimension(widthInPixels, heightInPixels));
        this.setBackground(Color.black);
        this.pacmanLeftImage = new ImageIcon(this.getClass().getResource("./pacmanLeft.png")).getImage();
        this.pacmanRightImage = new ImageIcon(getClass().getResource("./pacmanRight.png")).getImage();
        this.pacmanUpImage = new ImageIcon(getClass().getResource("./pacmanUp.png")).getImage();
        this.pacmanDownImage = new ImageIcon(getClass().getResource("./pacmanDown.png")).getImage();
        this.blueGhostImage = new ImageIcon(getClass().getResource("./blueGhost.png")).getImage();
        this.orangeGhostImage = new ImageIcon(getClass().getResource("./orangeGhost.png")).getImage();
        this.redGhostImage = new ImageIcon(getClass().getResource("./redGhost.png")).getImage();
        this.pinkGhostImage = new ImageIcon(getClass().getResource("./pinkGhost.png")).getImage();
        this.wallImage = new ImageIcon(getClass().getResource("./wall.png")).getImage();
        load();
        this.addKeyListener(this);
        this.setFocusable(true);
        gameLoop = new Timer(50, this);
        for(Block ghost: ghosts){
            ghost.setDirection(new Random().nextInt(4));
        }
        gameLoop.start();


    }

    public void load() {
        for (int row = 0; row < 21; row++) {
            for (int column = 0; column < 19; column++) {
                char character = map[row].charAt(column);
                int posX = column * 32;
                int posY = row * 32;
                switch (character) {
                    case 'X' ->
                        walls.add(new Block(wallImage, posX, posY, 32, 32));
                    case 'P' ->
                        pacman = new Block(pacmanLeftImage, posX, posY, 32, 32);
                    case 'b' ->
                        ghosts.add(new Block(blueGhostImage, posX, posY, 32, 32));
                    case 'o' ->
                        ghosts.add(new Block(orangeGhostImage, posX, posY, 32, 32));
                    case 'r' ->
                        ghosts.add(new Block(redGhostImage, posX, posY, 32, 32));
                    case 'p' ->
                        ghosts.add(new Block(pinkGhostImage, posX, posY, 32, 32));
                    case ' '->
                        food.add(new Block(posX+14, posY+14, 4, 4));
                }

            }
        }
        System.out.println(ghosts.size());
        System.out.println(walls.size());
        System.out.println(food.size());
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g) {
        for (Block wall : walls) {
            g.drawImage(wallImage, wall.x, wall.y, wall.width, wall.height, null);
        }
        for (Block ghost : ghosts) {
            g.drawImage(ghost.image, ghost.x, ghost.y, ghost.width, ghost.height, null);
        }
        g.setColor(Color.YELLOW);
        for (Block singleFood : food) {
            g.fillRect(singleFood.x, singleFood.y, singleFood.width, singleFood.height);
        }
        g.drawImage(pacman.image, pacman.x, pacman.y, pacman.width, pacman.height,null);
    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_UP){
            pacman.setDirection('U');
            pacman.image = pacmanUpImage;

        }
        else if(e.getKeyCode() == KeyEvent.VK_DOWN){
            pacman.setDirection('D');
            pacman.image = pacmanDownImage;
        }
        else if(e.getKeyCode() == KeyEvent.VK_RIGHT){
            pacman.setDirection('R');
            pacman.image = pacmanRightImage;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT){
            pacman.setDirection('L');
            pacman.image = pacmanLeftImage;
            
        }

    }
    public void move(){
        Random random;
        pacman.y += pacman.velocityY;
        pacman.x += pacman.velocityX;
        for(Block wall: walls){
            if(collision(pacman, wall)){
                pacman.x -= pacman.velocityX;
                pacman.y -= pacman.velocityY;
            }
        }
        
        /*for(Block ghost : ghosts){
            random = new Random();
            if(ghost.y == pixelsPerBlock*9 && ghost.direction != 'U' && ghost.direction != 'D'){
                ghost.setDirection(new Random().nextInt(4));
            }
            ghost.x += ghost.velocityX;
            ghost.y += ghost.velocityY;
            for (Block wall : walls){
                if(collision(ghost, wall)){
                    ghost.x -= ghost.velocityX;
                    ghost.y -= ghost.velocityY; 
                    ghost.setDirection(random.nextInt(4));
                }
            }
        }*/

    }
    
    public static boolean collision(Block a, Block b){
        return a.x < b.x + b.width &&
        a.x + a.width > b.x &&
        a.y < b.y + b.height &&
        a.y + a.height > b.y;
    } 
}

