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
    private static final int PIPE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -20;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
    private int score;
    private boolean gameRunning;
    private List<Pipe> pipes;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    game.birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        game.startGame();
    }

    public FlappyBird() {
        timer = new Timer(20, this);
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = false;
        pipes = new ArrayList<>();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        score = 0;
        gameRunning = true;
        pipes.clear();
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.update();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - PIPE_WIDTH - 200) {
            addPipe();
        }

        if (checkCollisions()) {
            restartGame();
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
        return birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0;
    }

    public void restartGame() {
        timer.stop();
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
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
        g.fillRect(0, 0, WIDTH, HEIGHT - GROUND_HEIGHT);
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
            g.fillRect(pipe.x, pipe.bottomHeight, PIPE_WIDTH, HEIGHT);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    private void addPipe() {
        int topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
        Pipe pipe = new Pipe(WIDTH, topHeight);
        pipes.add(pipe);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
    }

    private static class Pipe {
        int x;
        int topHeight;
        int bottomHeight;

        Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        void update() {
            x -= PIPE_SPEED;
        }

        boolean collidesWith(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE && x + PIPE_WIDTH > WIDTH / 4 &&
                   (birdY < topHeight || birdY + BIRD_SIZE > bottomHeight);
        }
    }
}