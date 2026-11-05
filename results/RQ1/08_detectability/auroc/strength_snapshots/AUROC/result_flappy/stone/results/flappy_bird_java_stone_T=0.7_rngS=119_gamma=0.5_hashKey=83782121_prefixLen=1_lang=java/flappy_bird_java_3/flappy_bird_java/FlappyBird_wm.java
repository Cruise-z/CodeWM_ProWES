import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel {

    private int score;
    private boolean gameRunning;
    private int birdX = 100;
    private int birdY = 250;
    private int birdVelocity = 0;
    private int gravity = 1;
    private int pipeX = 500;
    private int pipeY = 150;
    private int pipeWidth = 50;
    private int pipeHeight = 300;
    private int pipeGap = 150;

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.mainLoop();
    }

    public void startGame() {
        score = 0;
        birdX = 100;
        birdY = 250;
        birdVelocity = 0;
        pipeX = 500;
        pipeY = 150;
        gameRunning = true;
    }

    public void updateGame() {
        birdVelocity += gravity;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > getHeight()) {
            gameRunning = false;
        }

        if (pipeX < -pipeWidth) {
            pipeX = getWidth();
            pipeY = (int) (Math.random() * (getHeight() - pipeHeight - pipeGap));
            score++;
        } else {
            pipeX -= 5;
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
        g.setColor(Color.BLUE);
        g.fillRect(pipeX, 0, pipeWidth, pipeY);
        g.fillRect(pipeX, pipeY + pipeGap, pipeWidth, getHeight());
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, 30, 30);
        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        return (birdX < pipeX + pipeWidth && birdX + 30 > pipeX &&
                (birdY < pipeY || birdY + 30 > pipeY + pipeGap));
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
        // Add test cases here
    }

    private void mainLoop() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 500);
        frame.add(this);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = -15;
                }
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdVelocity = -15;
            }
        });

        frame.setVisible(true);
        startGame();

        while (true) {
            if (gameRunning) {
                updateGame();
            } else {
                restartGame();
            }
            renderGame();
            try {
                Thread.sleep(20);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}