import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int upperPipeHeight;
    private int lowerPipeHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        upperPipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        lowerPipeHeight = upperPipeHeight + PIPE_GAP;
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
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
        g.fillOval((WIDTH / 2) - (BIRD_SIZE / 2), birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, upperPipeHeight);
        g.fillRect(pipeX, lowerPipeHeight, PIPE_WIDTH, HEIGHT - lowerPipeHeight);
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (pipeX <= -PIPE_WIDTH) {
            pipeX = WIDTH;
            upperPipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            lowerPipeHeight = upperPipeHeight + PIPE_GAP;
            score++;
        } else {
            pipeX -= 5;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private boolean checkCollisions() {
        // Check bird collision with ground
        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            return true;
        }
        // Check bird collision with pipes
        if (pipeX <= (WIDTH / 2) + (BIRD_SIZE / 2) && pipeX + PIPE_WIDTH >= (WIDTH / 2) - (BIRD_SIZE / 2)) {
            if (birdY <= upperPipeHeight || birdY + BIRD_SIZE >= lowerPipeHeight) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        timer.stop();
        initGame();
        repaint();
    }

    public void runTests() {
        // Simple test to check if the game initializes correctly
        initGame();
        assert birdY == HEIGHT / 2 : "Bird Y position should be at the center";
        assert birdVelocity == 0 : "Bird velocity should be zero at start";
        assert score == 0 : "Score should be zero at start";
        assert gameRunning : "Game should be running";

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests after setting up the game frame
    }
}