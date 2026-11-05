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
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int velocityY;
    private int score;
    private boolean gameRunning;
    private List<Pipe> pipes;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);

        game.startGame();
        game.runTests();
    }

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    velocityY = -FLAP_STRENGTH;
                }
            }
        });
    }

    public void startGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        score = 0;
        gameRunning = true;
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));
        timer = new Timer(20, this);
        timer.start();
    }

    public void updateGame() {
        birdY += velocityY;
        velocityY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.x -= PIPE_SPEED;
        }

        if (pipes.get(0).x + PIPE_WIDTH < 0) {
            pipes.remove(0);
            pipes.add(new Pipe(WIDTH));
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
        for (Pipe pipe : pipes) {
            if (birdX + BIRD_SIZE > pipe.x && birdX < pipe.x + PIPE_WIDTH) {
                if (birdY < pipe.topHeight || birdY + BIRD_SIZE > pipe.topHeight + PIPE_GAP) {
                    return true;
                }
            }
        }
        return birdY >= HEIGHT - BIRD_SIZE || birdY <= 0;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and updates correctly
        System.out.println("Running tests...");
        startGame();
        for (int i = 0; i < 100; i++) {
            updateGame();
        }
        System.out.println("Test completed. Final score: " + score);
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
        g.fillRect(birdX, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT);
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
            renderGame();
        } else {
            restartGame();
        }
    }

    private static class Pipe {
        int x;
        int topHeight;

        Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        }
    }
}