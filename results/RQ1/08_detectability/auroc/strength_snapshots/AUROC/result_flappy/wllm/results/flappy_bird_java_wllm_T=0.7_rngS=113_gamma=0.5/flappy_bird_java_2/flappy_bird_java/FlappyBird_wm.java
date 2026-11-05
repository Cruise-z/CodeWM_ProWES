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
    private static final int BIRD_SIZE = 20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = 20;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        game.startGame();
    }

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocityY = -JUMP_STRENGTH;
                }
            }
        });
    }

    public void startGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;

        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        // Update bird position
        birdY += velocityY;
        velocityY += GRAVITY;

        // Check ground collision
        if (birdY + BIRD_SIZE >= HEIGHT - GROUND_HEIGHT) {
            gameRunning = false;
            return;
        }

        // Update pipe positions
        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        // Remove off-screen pipes
        pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < 0);

        // Add new pipes
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            int pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + 50;
            pipes.add(new Pipe(WIDTH, pipeHeight));
        }

        // Check collisions
        if (checkCollisions()) {
            gameRunning = false;
            return;
        }

        // Increase score
        for (Pipe pipe : pipes) {
            if (pipe.x + PIPE_WIDTH < birdX && !pipe.scored) {
                score++;
                pipe.scored = true;
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdX < pipe.x + PIPE_WIDTH &&
                birdX + BIRD_SIZE > pipe.x &&
                birdY < pipe.height) {
                return true;
            }
            if (birdX < pipe.x + PIPE_WIDTH &&
                birdX + BIRD_SIZE > pipe.x &&
                birdY + BIRD_SIZE > pipe.height + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        timer.stop();
        startGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw background
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.height);
            g.fillRect(pipe.x, pipe.height + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.height - PIPE_GAP);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private static class Pipe {
        int x;
        int height;
        boolean scored;

        Pipe(int x, int height) {
            this.x = x;
            this.height = height;
            this.scored = false;
        }
    }
}