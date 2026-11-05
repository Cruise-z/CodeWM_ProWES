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
    private static final int FLAP_STRENGTH = -15;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;
    private static final int SPAWN_INTERVAL = 2000;

    private Timer timer;
    private int birdY;
    private int velocity;
    private int score;
    private boolean gameRunning;
    private java.util.List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    flap();
                }
            }
        });
        resetGame();
    }

    private void resetGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        score = 0;
        gameRunning = true;
        pipes = new java.util.ArrayList<>();
        timer = new Timer(20, this);
        timer.start();
        spawnPipes();
    }

    private void startGame() {
        resetGame();
    }

    private void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        birdY += velocity;
        velocity += GRAVITY;

        // Update pipes
        for (Pipe pipe : pipes) {
            pipe.update();
        }

        // Remove off-screen pipes
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);

        // Check collisions
        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
    }

    private void renderGame() {
        repaint();
    }

    private boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collides(birdY)) {
                return true;
            }
        }
        return birdY <= 0 || birdY >= HEIGHT - BIRD_HEIGHT;
    }

    private void restartGame() {
        if (!gameRunning) {
            resetGame();
        }
    }

    private void runTests() {
        // Placeholder for test cases
        System.out.println("Running tests...");
        // Add test cases here
        System.out.println("Tests completed.");
    }

    private void flap() {
        velocity = FLAP_STRENGTH;
    }

    private void spawnPipes() {
        Timer pipeSpawnTimer = new Timer(SPAWN_INTERVAL, e -> {
            pipes.add(new Pipe());
        });
        pipeSpawnTimer.start();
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
        g.fillRect(WIDTH / 4, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.runTests(); // Run tests after the window is visible
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            bottomHeight = topHeight + PIPE_GAP;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public boolean collides(int birdY) {
            return x <= WIDTH / 4 + BIRD_WIDTH && x + PIPE_WIDTH >= WIDTH / 4 &&
                   (birdY <= topHeight || birdY + BIRD_HEIGHT >= bottomHeight);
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
    }
}