import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Timer;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int GAP_SIZE = 150;
    private static final int PIPE_WIDTH = 50;
    private static final int GRAVITY = 2;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_SPEED = 4;

    private int birdY = HEIGHT / 2;
    private int birdVelocity = 0;
    private int pipeX = WIDTH;
    private int pipeHeight;
    private int score = 0;
    private boolean gameRunning = true;

    private Timer timer;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.setSize(WIDTH, HEIGHT);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        game.startGame();
    }

    public void startGame() {
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdVelocity = JUMP_STRENGTH;
            }
        });
        setFocusable(true);

        timer = new Timer(20, this);
        timer.start();

        generatePipes();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        pipeX -= PIPE_SPEED;

        if (pipeX < -PIPE_WIDTH) {
            generatePipes();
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
        if (birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE) {
            return true;
        }
        if (pipeX < BIRD_SIZE && pipeX + PIPE_WIDTH > 0) {
            if (birdY < pipeHeight || birdY + BIRD_SIZE > pipeHeight + GAP_SIZE) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        score = 0;
        gameRunning = true;
        timer.start();
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
    }

    private void generatePipes() {
        pipeHeight = (int) (Math.random() * (HEIGHT - GAP_SIZE - BIRD_SIZE)) + BIRD_SIZE;
        pipeX = WIDTH;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw bird
        g.fillRect(50, birdY, BIRD_SIZE, BIRD_SIZE);

        // Draw pipes
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + GAP_SIZE, PIPE_WIDTH, HEIGHT - pipeHeight - GAP_SIZE);

        // Draw score
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }
}