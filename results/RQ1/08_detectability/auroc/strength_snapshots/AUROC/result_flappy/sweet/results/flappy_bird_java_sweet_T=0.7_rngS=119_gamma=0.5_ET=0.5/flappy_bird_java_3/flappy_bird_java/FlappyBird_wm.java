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
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
    private List<Pipe> pipes;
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
                    velocityY = JUMP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                    restartGame();
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes = new ArrayList<>();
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
        drawScore(g);
        drawGround(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGround(Graphics g) {
        g.setColor(Color.ORANGE);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.drawString("Press R to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private void updateGame() {
        if (gameRunning) {
            birdY += velocityY;
            velocityY += GRAVITY;

            for (Pipe pipe : pipes) {
                pipe.move();
                if (pipe.getX() + PIPE_WIDTH < 0) {
                    pipes.remove(pipe);
                    score++;
                }
            }

            if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE || birdY <= 0 || checkCollisions()) {
                gameRunning = false;
                timer.stop();
            }

            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
                pipes.add(new Pipe(WIDTH));
            }
        }
    }

    private boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdX < pipe.getX() + PIPE_WIDTH && birdX + BIRD_SIZE > pipe.getX()) {
                if (birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        initGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and stops correctly
        System.out.println("Running tests...");
        initGame();
        System.out.println("Initial state: birdX=" + birdX + ", birdY=" + birdY + ", velocityY=" + velocityY);
        System.out.println("Adding a pipe at x=WIDTH");
        pipes.add(new Pipe(WIDTH));
        System.out.println("First pipe position: x=" + pipes.get(0).getX() + ", topHeight=" + pipes.get(0).getTopHeight() + ", bottomHeight=" + pipes.get(0).getBottomHeight());
        System.out.println("Simulating jump");
        velocityY = JUMP_STRENGTH;
        updateGame();
        System.out.println("After jump: birdY=" + birdY);
        System.out.println("Simulating gravity");
        updateGame();
        System.out.println("After gravity: birdY=" + birdY);
        System.out.println("Test completed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        flappyBird.runTests(); // Run tests after setting up the game
    }

    private static class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }

        public void move() {
            x -= 5;
        }
    }
}