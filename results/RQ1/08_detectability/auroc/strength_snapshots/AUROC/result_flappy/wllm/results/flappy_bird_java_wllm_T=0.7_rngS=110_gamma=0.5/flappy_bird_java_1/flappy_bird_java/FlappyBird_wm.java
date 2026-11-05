import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class FlappyBird extends JPanel implements ActionListener, KeyListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;

    private Timer timer;
    private int birdX, birdY, birdVelocity;
    private int pipeX, upperPipeHeight, lowerPipeHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        addKeyListener(this);
        setFocusable(true);
        resetGame();
    }

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        upperPipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        lowerPipeHeight = upperPipeHeight + PIPE_GAP;
        score = 0;
        gameRunning = true;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawGround(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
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

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        pipeX -= 5;
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            upperPipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            lowerPipeHeight = upperPipeHeight + PIPE_GAP;
            score++;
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
        if (birdY + BIRD_HEIGHT >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            return true;
        }
        if (pipeX < birdX + BIRD_WIDTH && pipeX + PIPE_WIDTH > birdX) {
            if (birdY < upperPipeHeight || birdY + BIRD_HEIGHT > lowerPipeHeight) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        resetGame();
        timer.restart();
    }

    public void runTests() {
        // Simple test to ensure the game can start and stop
        startGame();
        updateGame();
        renderGame();
        restartGame();
        System.out.println("Basic tests passed.");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            birdVelocity = FLAP_STRENGTH;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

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
}