import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel {
    private int score = 0;
    private boolean gameRunning = false;
    private int birdY = 200;
    private int pipeX = 400;
    private int pipeY = 200;
    private int pipeWidth = 50;
    private int pipeHeight = 200;
    private int gravity = 2;
    private int lift = -20;
    private int velocity = 0;

    public static void main(String[] args) {
        FlappyBird flappyBird = new FlappyBird();
        flappyBird.startGame();
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.add(this);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    flap();
                }
            }
        });
        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                flap();
            }
        });
        gameRunning = true;
        runGameLoop();
    }

    private void runGameLoop() {
        while (gameRunning) {
            updateGame();
            renderGame();
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        restartGame();
    }

    public void updateGame() {
        velocity += gravity;
        birdY += velocity;
        pipeX -= 5;
        if (pipeX < -pipeWidth) {
            pipeX = 800;
            pipeY = 200 + (int) (Math.random() * 200);
            score++;
        }
        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        // Draw the bird
        g.fillRect(50, birdY, 20, 20);
        // Draw the pipes
        g.fillRect(pipeX, 0, pipeWidth, pipeY - pipeHeight / 2);
        g.fillRect(pipeX, pipeY + pipeHeight / 2, pipeWidth, 600);
        // Draw the score
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        // Check collision with pipes
        if ((birdY < pipeY - pipeHeight / 2 || birdY > pipeY + pipeHeight / 2)
                && (pipeX <= 70 && pipeX >= 30)) {
            return true;
        }
        // Check collision with ground or ceiling
        if (birdY < 0 || birdY > 600 - 20) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        birdY = 200;
        pipeX = 400;
        pipeY = 200;
        score = 0;
        velocity = 0;
        gameRunning = true;
        runGameLoop();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test case
        if (checkCollisions()) {
            System.out.println("Collision detection test failed.");
        } else {
            System.out.println("Collision detection test passed.");
        }
        // More tests can be added as needed
    }

    private void flap() {
        velocity = lift;
    }
}