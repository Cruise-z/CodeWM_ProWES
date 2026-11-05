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
    private int birdVelocity = 0;
    private int pipeX = 400;
    private int pipeY = 150;

    public static void main(String[] args) {
        FlappyBird flappyBird = new FlappyBird();
        flappyBird.startGame();
    }

    public void startGame() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.add(this);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = -10;
                }
            }
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdVelocity = -10;
            }
        });

        gameRunning = true;
        while (gameRunning) {
            updateGame();
            repaint();
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        restartGame();
        runTests();
    }

    public void updateGame() {
        birdVelocity += 1;
        birdY += birdVelocity;

        if (pipeX < -50) {
            pipeX = 400;
            pipeY = 150 + (int) (Math.random() * 150);
            score++;
        } else {
            pipeX -= 5;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame(Graphics g) {
        // Draw background
        g.clearRect(0, 0, getWidth(), getHeight());
        g.drawString("Score: " + score, 10, 20);

        // Draw bird
        g.fillRect(50, birdY, 20, 20);

        // Draw pipes
        g.fillRect(pipeX, 0, 50, pipeY - 100);
        g.fillRect(pipeX, pipeY + 100, 50, 300);
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY > 380) {
            return true;
        }
        if (pipeX <= 70 && pipeX >= 30) {
            if (birdY < pipeY - 100 || birdY > pipeY + 100) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        score = 0;
        birdY = 200;
        birdVelocity = 0;
        pipeX = 400;
        pipeY = 150;
        gameRunning = true;
        startGame();
    }

    public void runTests() {
        // Simple self-test: Check if the bird starts at the correct position
        if (birdY != 200 || score != 0) {
            System.out.println("Test failed: Initial state is incorrect.");
        } else {
            System.out.println("Test passed: Initial state is correct.");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }
}