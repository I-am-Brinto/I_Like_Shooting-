package project;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class ShooterGame extends JPanel implements ActionListener, KeyListener {

    Timer timer;
    int playerX = 250;
    ArrayList<Rectangle> bullets = new ArrayList<>();
    ArrayList<Rectangle> enemies = new ArrayList<>();
    Random rand = new Random();
    int score = 0;
    boolean gameOver = false;

    public ShooterGame() {
        JFrame frame = new JFrame("Shooter vs Invaders");
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.addKeyListener(this);
        frame.setResizable(false);
        frame.setVisible(true);

        startGame();
    }

    void startGame() {
        playerX = 250;
        bullets.clear();
        enemies.clear();
        score = 0;
        gameOver = false;
        timer = new Timer(20, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Player
        g.setColor(Color.CYAN);
        g.fillRect(playerX, 500, 50, 20);

        // Bullets
        g.setColor(Color.YELLOW);
        for (Rectangle bullet : bullets) {
            g.fillRect(bullet.x, bullet.y, bullet.width, bullet.height);
        }


        g.setColor(Color.RED);
        for (Rectangle enemy : enemies) {
            g.fillRect(enemy.x, enemy.y, enemy.width, enemy.height);
        }


        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + score, 20, 30);

        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.setColor(Color.ORANGE);
            g.drawString("GAME OVER", 180, 250);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Press SPACE to Restart", 190, 300);
            g.drawString("Press X to Exit", 210, 330);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            Iterator<Rectangle> bulletIter = bullets.iterator();
            while (bulletIter.hasNext()) {
                Rectangle bullet = bulletIter.next();
                bullet.y -= 10;
                if (bullet.y < 0) bulletIter.remove();
            }


            if (rand.nextInt(30) == 0) {
                int enemyX = rand.nextInt(550);
                enemies.add(new Rectangle(enemyX, 0, 40, 20));
            }


            Iterator<Rectangle> enemyIter = enemies.iterator();
            while (enemyIter.hasNext()) {
                Rectangle enemy = enemyIter.next();
                enemy.y += 2;

                Rectangle playerRect = new Rectangle(playerX, 500, 50, 20);
                if (enemy.intersects(playerRect)) {
                    gameOver = true;
                    timer.stop();
                } else if (enemy.y > 550) {
                    enemyIter.remove(); // Just remove, don't end game
                }
            }


            Iterator<Rectangle> bulletIter2 = bullets.iterator();
            while (bulletIter2.hasNext()) {
                Rectangle bullet = bulletIter2.next();
                Iterator<Rectangle> enemyIter2 = enemies.iterator();
                while (enemyIter2.hasNext()) {
                    Rectangle enemy = enemyIter2.next();
                    if (bullet.intersects(enemy)) {
                        bulletIter2.remove();
                        enemyIter2.remove();
                        score += 10;
                        break;
                    }
                }
            }

            repaint();
        }
    }

    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if (!gameOver) {
            if (key == KeyEvent.VK_LEFT && playerX > 0) playerX -= 15;
            if (key == KeyEvent.VK_RIGHT && playerX < 550) playerX += 15;
            if (key == KeyEvent.VK_SPACE) {
                bullets.add(new Rectangle(playerX + 20, 480, 5, 10));
            }
        } else {
            // Restart
            if (key == KeyEvent.VK_SPACE) {
                startGame();
            }
            // Exit
            if (key == KeyEvent.VK_X) {
                System.exit(0);
            }
        }

        repaint();
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new ShooterGame();
    }
}
