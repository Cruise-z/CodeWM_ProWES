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
    private static final int BIRD_HEIGHT = 32;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX = WIDTH / 4;
    private int birdY = HEIGHT / 2;
    private int velocityY = 0;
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
        pipes = new ArrayList<>();
        startGame();
    }

    public void startGame() {
        score = 0;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes.clear();
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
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

        for (Pipe pipe : pipes) {
            if (pipe.x + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
                break;
            }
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
        for (Pipe pipe : pipes) {
            if (birdX < pipe.x + PIPE_WIDTH && birdX + BIRD_WIDTH > pipe.x &&
                (birdY < pipe.topHeight || birdY + BIRD_HEIGHT > pipe.topHeight + PIPE_GAP)) {
                return true;
            }
        }
        return birdY < 0 || birdY + BIRD_HEIGHT > HEIGHT;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Simple test to ensure the game can start and stop
        startGame();
        if (gameRunning) {
            System.out.println("Test passed: Game started successfully.");
        } else {
            System.out.println("Test failed: Game did not start.");
        }

        // Simulate a jump
        velocityY = JUMP_STRENGTH;
        updateGame();
        if (velocityY != JUMP_STRENGTH + GRAVITY) {
            System.out.println("Test passed: Bird jumps correctly.");
        } else {
            System.out.println("Test failed: Bird does not jump correctly.");
        }

        // Simulate collision with ground
        birdY = HEIGHT - BIRD_HEIGHT + 1;
        updateGame();
        if (!gameRunning) {
            System.out.println("Test passed: Collision with ground detected.");
        } else {
            System.out.println("Test failed: Collision with ground not detected.");
        }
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
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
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
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird flappyBird = new FlappyBird();
        frame.add(flappyBird);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        flappyBird.runTests();
    }

    private static class Pipe {
        int x;
        int topHeight;

        Pipe() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        }
    }
}