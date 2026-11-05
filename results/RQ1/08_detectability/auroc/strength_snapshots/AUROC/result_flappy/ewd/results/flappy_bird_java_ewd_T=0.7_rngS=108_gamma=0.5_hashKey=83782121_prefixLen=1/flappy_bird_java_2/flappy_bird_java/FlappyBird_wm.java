import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_X_POSITION = 100;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = -20;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int birdYPosition;
    private int birdVelocity;
    private int pipeXPosition;
    private int pipeYPosition;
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
                    birdVelocity = JUMP_STRENGTH;
                }
            }
        });

        initializeGame();
    }

    public void initializeGame() {
        birdYPosition = HEIGHT / 2;
        birdVelocity = 0;
        pipeXPosition = WIDTH;
        pipeYPosition = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
        score = 0;
        gameRunning = true;
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += GRAVITY;
        birdYPosition += birdVelocity;

        pipeXPosition -= PIPE_SPEED;

        if (pipeXPosition < -PIPE_WIDTH) {
            pipeXPosition = WIDTH;
            pipeYPosition = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }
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
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(BIRD_X_POSITION, birdYPosition, 50, 50);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);

        // Draw top pipe
        g.fillRect(pipeXPosition, 0, PIPE_WIDTH, pipeYPosition);

        // Draw bottom pipe
        g.fillRect(pipeXPosition, pipeYPosition + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeYPosition - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        // Check collision with ground or ceiling
        if (birdYPosition <= 0 || birdYPosition + 50 >= HEIGHT) {
            return true;
        }

        // Check collision with pipes
        if (pipeXPosition <= BIRD_X_POSITION + 50 && pipeXPosition + PIPE_WIDTH >= BIRD_X_POSITION) {
            if (birdYPosition <= pipeYPosition || birdYPosition + 50 >= pipeYPosition + PIPE_GAP) {
                return true;
            }
        }

        return false;
    }

    public void restartGame() {
        initializeGame();
        startGame();
    }

    public void runTests() {
        // Implement test cases here
        System.out.println("Running tests...");
        // Example test: Check if the bird starts at the correct position
        assert birdYPosition == HEIGHT / 2 : "Bird does not start at the correct position";
        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(game);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
        game.runTests();
    }
}