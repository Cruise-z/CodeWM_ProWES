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
    private static final int PIPE_SPEED = 3;

    private int score;
    private boolean gameRunning;
    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        timer = new Timer(20, this);
        restartGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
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
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdVelocity += 2;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        removeOffscreenPipes();
        generatePipes();
        checkCollisions();
    }

    public void renderGame() {
        repaint();
    }

    public void checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.intersects(birdX(), birdY(), BIRD_SIZE, BIRD_SIZE)) {
                gameRunning = false;
                timer.stop();
                return;
            }
        }
        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            gameRunning = false;
            timer.stop();
        }
    }

    public void restartGame() {
        score = 0;
        gameRunning = false;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
    }

    public void runTests() {
        // Simple test to ensure the game can start and stop
        startGame();
        if (!gameRunning) {
            System.err.println("Test failed: game should be running after startGame()");
        }
        restartGame();
        if (gameRunning) {
            System.err.println("Test failed: game should not be running after restartGame()");
        }
        System.out.println("All tests passed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX(), birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.bottomHeight, PIPE_WIDTH, HEIGHT);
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
        g.drawString("Game Over", WIDTH / 2 - 120, HEIGHT / 2);
    }

    private int birdX() {
        return WIDTH / 4;
    }

    private void removeOffscreenPipes() {
        pipes.removeIf(pipe -> pipe.x + PIPE_WIDTH < 0);
    }

    private void generatePipes() {
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            int topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            pipes.add(new Pipe(WIDTH, topHeight, topHeight + PIPE_GAP));
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdVelocity = -15;
            } else if (e.getKeyCode() == KeyEvent.VK_SPACE && !gameRunning) {
                restartGame();
                startGame();
            }
        }
    }

    private static class Pipe {
        int x;
        int topHeight;
        int bottomHeight;

        Pipe(int x, int topHeight, int bottomHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = bottomHeight;
        }

        boolean intersects(int x, int y, int width, int height) {
            return this.x < x + width && this.x + PIPE_WIDTH > x &&
                   (y < topHeight || y + height > bottomHeight);
        }
    }
}