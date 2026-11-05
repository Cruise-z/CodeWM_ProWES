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
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 80;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 20;
    private static final int PIPE_SPEED = 5;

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
        frame.setResizable(false);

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
                    velocityY = -FLAP_STRENGTH;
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
        if (!gameRunning) {
            return;
        }

        birdY += velocityY;
        velocityY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        if (birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT) {
            gameRunning = false;
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - PIPE_WIDTH * 2) {
            addPipe();
        }

        for (Pipe pipe : pipes) {
            if (pipe.collidesWith(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT)) {
                gameRunning = false;
            }
        }

        removePassedPipes();
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Collisions are checked in updateGame method
        return !gameRunning;
    }

    public void restartGame() {
        timer.stop();
        pipes.clear();
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and updates correctly
        startGame();
        for (int i = 0; i < 100; i++) {
            updateGame();
        }
        System.out.println("Test completed with score: " + score);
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

    private void addPipe() {
        int topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private void removePassedPipes() {
        pipes.removeIf(pipe -> pipe.x < -PIPE_WIDTH);
        for (Pipe pipe : pipes) {
            if (pipe.x + PIPE_WIDTH < birdX && !pipe.scored) {
                score++;
                pipe.scored = true;
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
        if (!gameRunning) {
            timer.stop();
        }
    }

    private static class Pipe {
        int x;
        int topHeight;
        boolean scored;

        Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.scored = false;
        }

        void update() {
            x -= PIPE_SPEED;
        }

        boolean collidesWith(int birdX, int birdY, int birdWidth, int birdHeight) {
            return (birdX < x + PIPE_WIDTH && birdX + birdWidth > x &&
                    (birdY < topHeight || birdY + birdHeight > topHeight + PIPE_GAP));
        }
    }
}