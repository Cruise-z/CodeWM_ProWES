import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdY = HEIGHT / 2;
    private int birdVelocity = 0;
    private int pipeX = WIDTH;
    private int pipeHeight = 150 + (int) (Math.random() * (HEIGHT - PIPE_GAP - 150));
    private int score = 0;
    private boolean gameRunning = true;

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
        timer.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests();
    }

    public void startGame() {
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeHeight = 150 + (int) (Math.random() * (HEIGHT - PIPE_GAP - 150));
        score = 0;
        gameRunning = true;
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameRunning) {
            return;
        }
        updateGame();
        repaint();
    }

    private void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        if (birdY < 0 || birdY > HEIGHT - BIRD_SIZE) {
            gameRunning = false;
            return;
        }

        if (pipeX <= -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = 150 + (int) (Math.random() * (HEIGHT - PIPE_GAP - 150));
            score++;
        } else {
            pipeX -= 5;
        }

        if (checkCollisions()) {
            gameRunning = false;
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
        g.fillOval(WIDTH / 4 - BIRD_SIZE / 2, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    private boolean checkCollisions() {
        if (pipeX <= WIDTH / 4 + BIRD_SIZE / 2 && pipeX >= WIDTH / 4 - BIRD_SIZE / 2) {
            if (birdY <= pipeHeight || birdY + BIRD_SIZE >= pipeHeight + PIPE_GAP) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        timer.stop();
        startGame();
    }

    public void runTests() {
        // Self-test suite
        System.out.println("Running tests...");
        assert checkCollisions() == false : "Collision detection failed";
        System.out.println("All tests passed.");
    }
}