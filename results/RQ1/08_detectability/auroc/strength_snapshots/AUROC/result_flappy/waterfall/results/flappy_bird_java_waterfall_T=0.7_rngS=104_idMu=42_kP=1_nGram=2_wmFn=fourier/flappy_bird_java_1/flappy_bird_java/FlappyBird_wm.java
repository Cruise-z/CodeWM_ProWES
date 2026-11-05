import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 32;
    private static final int BIRD_HEIGHT = 24;
    private static final int GAP_SIZE = 150;
    private static final int PIPE_WIDTH = 70;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;
    private static final int SPAWN_INTERVAL = 2000;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += JUMP_STRENGTH;
                }
            }
        });

        initGame();
    }

    private void initGame() {
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        timer = new Timer(20, this);
        timer.start();

        // Schedule pipe spawning
        Timer spawnTimer = new Timer(SPAWN_INTERVAL, e -> {
            int gapPosition = (int) (Math.random() * (HEIGHT - GAP_SIZE));
            pipes.add(new Pipe(WIDTH, gapPosition));
        });
        spawnTimer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);

        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getGapPosition());
            g.fillRect(pipe.getX(), pipe.getGapPosition() + GAP_SIZE, PIPE_WIDTH, HEIGHT - pipe.getGapPosition() - GAP_SIZE);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    private void updateGame() {
        birdY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.move();

            if (checkCollision(pipe)) {
                gameRunning = false;
                timer.stop();
            }

            if (pipe.getX() < -PIPE_WIDTH) {
                pipes.remove(pipe);
                score++;
            }
        }
    }

    private boolean checkCollision(Pipe pipe) {
        Rectangle birdRect = new Rectangle(WIDTH / 2 - BIRD_WIDTH / 2, birdY, BIRD_WIDTH, BIRD_HEIGHT);
        Rectangle upperPipeRect = new Rectangle(pipe.getX(), 0, PIPE_WIDTH, pipe.getGapPosition());
        Rectangle lowerPipeRect = new Rectangle(pipe.getX(), pipe.getGapPosition() + GAP_SIZE, PIPE_WIDTH, HEIGHT - pipe.getGapPosition() - GAP_SIZE);

        return birdRect.intersects(upperPipeRect) || birdRect.intersects(lowerPipeRect) || birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT;
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Simple self-test suite
        System.out.println("Running tests...");

        // Test collision detection
        Pipe testPipe = new Pipe(WIDTH / 2, HEIGHT / 2 - GAP_SIZE / 2);
        birdY = HEIGHT / 2 - GAP_SIZE / 2 - BIRD_HEIGHT;
        assert checkCollision(testPipe) : "Test failed: Collision detection";

        birdY = HEIGHT / 2 - GAP_SIZE / 2;
        assert !checkCollision(testPipe) : "Test failed: Collision detection";

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        flappyBird.runTests(); // Run tests after the game window is set up
    }

    private static class Pipe {
        private int x;
        private int gapPosition;

        public Pipe(int x, int gapPosition) {
            this.x = x;
            this.gapPosition = gapPosition;
        }

        public int getX() {
            return x;
        }

        public int getGapPosition() {
            return gapPosition;
        }

        public void move() {
            x -= PIPE_SPEED;
        }
    }
}