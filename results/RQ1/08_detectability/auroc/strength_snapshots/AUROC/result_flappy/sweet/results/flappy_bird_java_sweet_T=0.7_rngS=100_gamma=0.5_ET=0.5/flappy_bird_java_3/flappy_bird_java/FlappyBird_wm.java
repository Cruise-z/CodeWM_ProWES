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
    private static final int GROUND_HEIGHT = 50;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 15;
    private static final int PIPE_SPEED = 4;

    private Timer timer;
    private int birdY;
    private int velocity;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());

        birdY = HEIGHT / 2;
        velocity = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;

        timer = new Timer(20, this);
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        velocity = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        velocity += GRAVITY;
        birdY += velocity;

        // Check for ground collision
        if (birdY >= HEIGHT - GROUND_HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return;
        }

        // Update pipe positions
        for (Pipe pipe : pipes) {
            pipe.update();
        }

        // Remove off-screen pipes
        pipes.removeIf(pipe -> pipe.getX() < -PIPE_WIDTH);

        // Add new pipes
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            pipes.add(new Pipe(WIDTH));
        }

        // Check for collisions
        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collidesWith(birdY)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and updates correctly
        System.out.println("Running tests...");
        startGame();
        updateGame();
        renderGame();
        System.out.println("Tests completed.");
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
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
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
            score++;
        }
        renderGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                velocity = -FLAP_STRENGTH;
            } else if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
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

        public void update() {
            x -= PIPE_SPEED;
        }

        public boolean collidesWith(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE && x + PIPE_WIDTH > WIDTH / 4 &&
                   (birdY < topHeight || birdY + BIRD_SIZE > bottomHeight);
        }

        public void draw(Graphics g) {
            g.setColor(Color.GRAY);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, bottomHeight, PIPE_WIDTH, HEIGHT - bottomHeight);
        }

        public int getX() {
            return x;
        }
    }
}