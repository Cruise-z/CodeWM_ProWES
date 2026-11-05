import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int DELAY = 20;
    private static final int BIRD_WIDTH = 40;
    private static final int BIRD_HEIGHT = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;

    private Timer timer;
    private int birdX = 100;
    private int birdY = HEIGHT / 2;
    private int birdVelocity = 0;
    private int pipeX = WIDTH;
    private int pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));
    private int score = 0;
    private boolean gameRunning = false;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = -15;
                }
            }
        });
        timer = new Timer(DELAY, this);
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

    public void startGame() {
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) {
            return;
        }

        birdVelocity += 2;
        birdY += birdVelocity;

        if (birdY > HEIGHT || birdY < 0) {
            gameRunning = false;
        }

        pipeX -= 5;
        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        Rectangle birdRect = new Rectangle(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
        Rectangle topPipeRect = new Rectangle(pipeX, 0, PIPE_WIDTH, pipeY);
        Rectangle bottomPipeRect = new Rectangle(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY - PIPE_GAP);

        return birdRect.intersects(topPipeRect) || birdRect.intersects(bottomPipeRect);
    }

    public void restartGame() {
        birdX = 100;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipeX = WIDTH;
        pipeY = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        score = 0;
        gameRunning = true;
    }

    public void runTests() {
        // Self-test suite can be implemented here
        System.out.println("Running tests...");
        // Example test: Check initial game state
        assert birdX == 100 : "Initial birdX should be 100";
        assert birdY == HEIGHT / 2 : "Initial birdY should be half of HEIGHT";
        assert birdVelocity == 0 : "Initial birdVelocity should be 0";
        assert pipeX == WIDTH : "Initial pipeX should be WIDTH";
        assert score == 0 : "Initial score should be 0";
        assert !gameRunning : "Initial gameRunning should be false";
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
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeY);
        g.fillRect(pipeX, pipeY + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeY - PIPE_GAP);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }
}