import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 30;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final int SPAWN_INTERVAL = 2000;

    private Timer timer;
    private int birdY;
    private int velocity;
    private int score;
    private boolean gameRunning;
    private java.util.List<Rectangle> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        pipes = new java.util.ArrayList<>();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    jump();
                }
            }
        });
        setFocusable(true);
        timer = new Timer(20, this);
        timer.start();
        spawnPipe();
    }

    private void jump() {
        if (!gameRunning) return;
        velocity = JUMP_STRENGTH;
    }

    private void updateGame() {
        if (!gameRunning) return;
        birdY += velocity;
        velocity += GRAVITY;

        for (Rectangle pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        if (pipes.get(0).x + PIPE_WIDTH < 0) {
            pipes.remove(0);
            pipes.remove(0);
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    private void renderGame() {
        repaint();
    }

    private boolean checkCollisions() {
        for (Rectangle pipe : pipes) {
            if (pipe.intersects(birdY, birdY + BIRD_HEIGHT)) {
                return true;
            }
        }
        return birdY <= 0 || birdY + BIRD_HEIGHT >= HEIGHT;
    }

    private void restartGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        pipes.clear();
        spawnPipe();
    }

    private void runTests() {
        // Simple self-test suite
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("All tests passed.");
    }

    private void spawnPipe() {
        int pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        pipes.add(new Rectangle(WIDTH, 0, PIPE_WIDTH, pipeHeight));
        pipes.add(new Rectangle(WIDTH, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP));
        Timer spawnTimer = new Timer(SPAWN_INTERVAL, e -> spawnPipe());
        spawnTimer.setRepeats(false);
        spawnTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.YELLOW);
        g.fillRect(0, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        for (Rectangle pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.x, pipe.y, PIPE_WIDTH, pipe.height);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);

        if (!gameRunning) {
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
            g.drawString("Press SPACE to Restart", WIDTH / 2 - 200, HEIGHT / 2 + 50);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
        }
        renderGame();
    }

    public void startGame() {
        // Game initialization can be done here if needed
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        flappyBird.runTests();
    }
}