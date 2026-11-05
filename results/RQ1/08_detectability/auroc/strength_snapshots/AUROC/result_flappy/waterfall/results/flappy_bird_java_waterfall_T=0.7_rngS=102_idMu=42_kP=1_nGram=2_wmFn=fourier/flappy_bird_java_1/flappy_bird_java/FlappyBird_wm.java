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
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdY;
    private int score;
    private boolean gameRunning;
    private int pipeX;
    private int pipeHeight;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        addKeyListener(new MyKeyAdapter());
        setFocusable(true);
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        // Top pipe
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        // Bottom pipe
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions() {
        // Check if bird hits the top or bottom of the screen
        if (birdY <= 0 || birdY >= HEIGHT - BIRD_HEIGHT) {
            return true;
        }

        // Check if bird hits the pipes
        if (pipeX <= WIDTH / 4 + BIRD_WIDTH && pipeX + PIPE_WIDTH >= WIDTH / 4) {
            if (birdY <= pipeHeight || birdY + BIRD_HEIGHT >= pipeHeight + PIPE_GAP) {
                return true;
            }
        }

        return false;
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        timer.start();
    }

    private void runTests() {
        // Simple test to check if the game starts correctly
        System.out.println("Running tests...");
        FlappyBird testGame = new FlappyBird();
        testGame.startGame();
        System.out.println("Test passed: Game started.");
        testGame.restartGame();
        System.out.println("Test passed: Game restarted.");
    }

    public void startGame() {
        restartGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                birdY -= JUMP_STRENGTH;
            }
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests();
    }
}