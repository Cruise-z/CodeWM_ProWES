import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 100;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final int FPS = 60;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private int pipeX;
    private int pipeHeight;
    private int groundHeight;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = generateRandomPipeHeight();
        groundHeight = HEIGHT - 50;
        score = 0;
        gameRunning = true;
        timer = new Timer(1000 / FPS, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawGround(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        // Top pipe
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        // Bottom pipe
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT);
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, groundHeight, WIDTH, HEIGHT - groundHeight);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private int generateRandomPipeHeight() {
        return (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeHeight = generateRandomPipeHeight();
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public boolean checkCollisions() {
        // Check collision with pipes
        if (pipeX <= WIDTH / 2 && pipeX + PIPE_WIDTH >= WIDTH / 2) {
            if (birdY <= pipeHeight || birdY + BIRD_HEIGHT >= pipeHeight + PIPE_GAP) {
                return true;
            }
        }
        // Check collision with ground
        if (birdY + BIRD_HEIGHT >= groundHeight) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = generateRandomPipeHeight();
        score = 0;
        gameRunning = true;
    }

    public void runTests() {
        // Simple self-test: Check if the bird can jump without colliding with the top of the screen
        birdY = 0;
        if (checkCollisions()) {
            System.out.println("Test Failed: Bird collided with the top of the screen");
        } else {
            System.out.println("Test Passed: Bird did not collide with the top of the screen");
        }

        // Reset game state after test
        restartGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY += JUMP_STRENGTH;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        flappyBird.runTests();
    }
}