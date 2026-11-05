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
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdY += FLAP_STRENGTH;
                }
            }
        });
        initializeGame();
    }

    private void initializeGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initializeGame();
        repaint();
    }

    public void updateGame() {
        birdY += GRAVITY;
        for (Pipe pipe : pipes) {
            pipe.update();
        }
        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            pipes.add(new Pipe());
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
            if (pipe.collidesWith(birdY)) {
                return true;
            }
        }
        return birdY < 0 || birdY > HEIGHT - BIRD_SIZE;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Simple test to check if the bird can flap
        int initialBirdY = birdY;
        birdY += FLAP_STRENGTH;
        assert birdY < initialBirdY : "Flapping did not move the bird upwards";

        // Simple test to check gravity
        updateGame();
        assert birdY > initialBirdY : "Gravity did not pull the bird downwards";

        System.out.println("All tests passed.");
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
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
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
        g.setFont(new Font("Arial", Font.BOLD, 30));
        g.drawString("Score: " + score, WIDTH - 150, 50);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            renderGame();
        }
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

    private static class Pipe {
        int x;
        int topHeight;

        Pipe() {
            x = WIDTH;
            topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        }

        void update() {
            x -= 5;
            if (x + PIPE_WIDTH < 0) {
                FlappyBird.score++;
            }
        }

        boolean collidesWith(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE &&
                   (birdY < topHeight || birdY + BIRD_SIZE > topHeight + PIPE_GAP);
        }
    }
}