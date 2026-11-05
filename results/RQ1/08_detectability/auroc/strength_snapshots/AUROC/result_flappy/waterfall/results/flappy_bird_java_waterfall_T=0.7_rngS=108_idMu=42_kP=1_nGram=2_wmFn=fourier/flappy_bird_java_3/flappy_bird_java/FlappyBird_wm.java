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
    private static final int GAP_SIZE = 150;
    private static final int PIPE_WIDTH = 75;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 20;
    private static final int PIPE_SPEED = 5;
    private static final int INITIAL_PIPE_X = WIDTH;

    private Timer timer;
    private int birdY;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;
    private Font scoreFont;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        pipeX = INITIAL_PIPE_X;
        pipeHeight = generateRandomPipeHeight();
        score = 0;
        gameRunning = true;
        scoreFont = new Font("Arial", Font.BOLD, 24);

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY -= JUMP_STRENGTH;
                }
            }
        });
        setFocusable(true);
        startGame();
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += GRAVITY;
        pipeX -= PIPE_SPEED;

        if (pipeX + PIPE_WIDTH < 0) {
            pipeX = INITIAL_PIPE_X;
            pipeHeight = generateRandomPipeHeight();
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT) {
            return true;
        }
        if (pipeX <= BIRD_WIDTH && birdY <= pipeHeight) {
            return true;
        }
        if (pipeX <= BIRD_WIDTH && birdY >= pipeHeight + GAP_SIZE) {
            return true;
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        pipeX = INITIAL_PIPE_X;
        pipeHeight = generateRandomPipeHeight();
        score = 0;
        gameRunning = true;
        startGame();
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Add test cases
    }

    private int generateRandomPipeHeight() {
        return (int) (Math.random() * (HEIGHT - GAP_SIZE - 100) + 50);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(50, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + GAP_SIZE, PIPE_WIDTH, HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setFont(scoreFont);
        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}