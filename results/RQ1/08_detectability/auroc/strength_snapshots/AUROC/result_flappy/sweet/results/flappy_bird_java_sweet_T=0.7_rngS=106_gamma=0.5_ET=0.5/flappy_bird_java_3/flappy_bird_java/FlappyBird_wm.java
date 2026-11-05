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
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdX;
    private int birdY;
    private int birdVelocity;
    private List<Integer> pipePositions;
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
                    birdVelocity = FLAP_STRENGTH;
                }
            }
        });
        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipePositions = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    public void startGame() {
        initGame();
        repaint();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (int i = 0; i < pipePositions.size(); i++) {
            pipePositions.set(i, pipePositions.get(i) - 5);
        }

        if (!pipePositions.isEmpty() && pipePositions.get(0) < -PIPE_WIDTH) {
            pipePositions.remove(0);
            pipePositions.add(WIDTH);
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
        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            return true;
        }

        for (int i = 0; i < pipePositions.size(); i++) {
            int pipeX = pipePositions.get(i);
            if (birdX + BIRD_SIZE > pipeX && birdX < pipeX + PIPE_WIDTH) {
                int pipeTop = (HEIGHT - PIPE_GAP) / 2 - (int) (Math.random() * 200);
                if (birdY < pipeTop || birdY + BIRD_SIZE > pipeTop + PIPE_GAP) {
                    return true;
                }
            }
        }
        return false;
    }

    public void restartGame() {
        initGame();
        repaint();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        g.setColor(Color.GREEN.darker());
        for (int i = 0; i < pipePositions.size(); i++) {
            int pipeX = pipePositions.get(i);
            int pipeTop = (HEIGHT - PIPE_GAP) / 2 - (int) (Math.random() * 200);
            g.fillRect(pipeX, 0, PIPE_WIDTH, pipeTop);
            g.fillRect(pipeX, pipeTop + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeTop - PIPE_GAP);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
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
    }
}