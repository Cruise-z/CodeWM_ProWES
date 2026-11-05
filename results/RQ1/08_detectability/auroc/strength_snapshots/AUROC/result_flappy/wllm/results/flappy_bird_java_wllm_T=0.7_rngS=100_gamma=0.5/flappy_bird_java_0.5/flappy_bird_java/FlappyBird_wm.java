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
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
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
                }
            }
        });

        birdY = HEIGHT / 2;
        velocityY = 0;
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

        game.startGame();
        game.runTests();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdY += velocityY;
        velocityY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            pipes.add(new Pipe());
        }

        if (checkCollisions()) {
            gameRunning = false;
        }

        repaint();
    }

    public void renderGame() {
        // This method is implicitly called by repaint()
        // through the overridden paintComponent method.
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdY <= 0 || birdY + BIRD_HEIGHT >= HEIGHT) {
                return true;
            }
            if (pipe.getBounds().intersects(getBirdBounds())) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and runs without crashing
        System.out.println("Running tests...");
        startGame();
        updateGame();
        System.out.println("Test passed.");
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
        g.fillRect(100, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.topHeight - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    private Rectangle getBirdBounds() {
        return new Rectangle(100, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
    }

    private static class Pipe {
        int x;
        int topHeight;

        Pipe() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
        }

        Rectangle getBounds() {
            return new Rectangle(x, 0, PIPE_WIDTH, topHeight);
        }
    }
}