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
    private static final int GROUND_HEIGHT = 100;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -20;

    private Timer timer;
    private int birdY;
    private int birdVelocity;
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
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        timer = new Timer(20, this);
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = false;
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes.clear();
        score = 0;
        gameRunning = true;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.x -= 5;
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            int pipeHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP)) + 50;
            pipes.add(new Pipe(WIDTH, pipeHeight));
        }

        for (Pipe pipe : pipes) {
            if (pipe.x + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
                break;
            }
        }

        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 2 - BIRD_SIZE / 2, birdY, BIRD_SIZE, BIRD_SIZE);

        for (Pipe pipe : pipes) {
            g.setColor(Color.GRAY);
            g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.height);
            g.fillRect(pipe.x, pipe.height + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.height - PIPE_GAP);
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        if (birdY < 0 || birdY + BIRD_SIZE > HEIGHT - GROUND_HEIGHT) {
            return true;
        }

        for (Pipe pipe : pipes) {
            if (birdY < pipe.height || birdY + BIRD_SIZE > pipe.height + PIPE_GAP) {
                if (birdX() >= pipe.x && birdX() <= pipe.x + PIPE_WIDTH) {
                    return true;
                }
            }
        }

        return false;
    }

    public void restartGame() {
        timer.stop();
        gameRunning = false;
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    private int birdX() {
        return WIDTH / 2 - BIRD_SIZE / 2;
    }

    private static class Pipe {
        int x;
        int height;

        Pipe(int x, int height) {
            this.x = x;
            this.height = height;
        }
    }
}