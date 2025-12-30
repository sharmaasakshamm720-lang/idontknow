import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class Main extends JPanel implements ActionListener, KeyListener {

    // Window
    private final int WIDTH = 400;
    private final int HEIGHT = 600;

    // Player car
    private int carX = 170;
    private int carY = 480;
    private final int carWidth = 50;
    private final int carHeight = 80;

    // Enemy cars
    private ArrayList<Rectangle> enemies = new ArrayList<>();
    private Random rand = new Random();

    // Game
    private Timer timer;
    private int score = 0;
    private boolean gameOver = false;

    public Main() {
        JFrame frame = new JFrame("Car Game");
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(this);
        frame.addKeyListener(this);
        frame.setResizable(false);
        frame.setVisible(true);

        timer = new Timer(16, this); // ~60 FPS
        timer.start();
    }

    public static void main(String[] args) {
        new Main();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Road
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Lane lines
        g.setColor(Color.WHITE);
        for (int i = 0; i < HEIGHT; i += 40) {
            g.fillRect(WIDTH / 2 - 5, i, 10, 20);
        }

        // Player car
        g.setColor(Color.BLUE);
        g.fillRect(carX, carY, carWidth, carHeight);

        // Enemy cars
        g.setColor(Color.RED);
        for (Rectangle r : enemies) {
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        // Score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 25);

        // Game over
        if (gameOver) {
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 90, 300);
            timer.stop();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameOver) return;

        score++;

        // Spawn enemies
        if (rand.nextInt(20) == 0) {
            int x = rand.nextInt(3) * 120 + 40;
            enemies.add(new Rectangle(x, -100, 50, 80));
        }

        // Move enemies
        for (Rectangle r : enemies) {
            r.y += 6;

            // Collision
            if (r.intersects(new Rectangle(carX, carY, carWidth, carHeight))) {
                gameOver = true;
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && carX > 40) {
            carX -= 20;
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT && carX < WIDTH - 90) {
            carX += 20;
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
