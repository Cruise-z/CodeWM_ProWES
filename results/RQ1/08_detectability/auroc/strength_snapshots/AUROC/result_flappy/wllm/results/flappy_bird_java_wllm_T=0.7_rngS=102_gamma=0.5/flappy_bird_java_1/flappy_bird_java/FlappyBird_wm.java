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
    private static final int BIRD_WIDTH = 34;
    private static final int BIRD_HEIGHT = 24;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = -15;

    private Timer timer;
    private int birdX, birdY;
    private int velocityY;
    private List<Pipe> pipes;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        initGame();
    }

    private void initGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        velocityY = 0;
        pipes = new ArrayList<>();
        score = 0;
        gameRunning = true;
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), pipe.getTopHeight(), PIPE_WIDTH, HEIGHT - pipe.getTopHeight());
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
    }

    private void updateGame() {
        if (!gameRunning) return;

        birdY += velocityY;
        velocityY += GRAVITY;

        for (Pipe pipe : pipes) {
            pipe.move();
            if (pipe.getX() == birdX) {
                score++;
            }
            if (checkCollision(pipe)) {
                gameRunning = false;
                timer.stop();
            }
        }

        if (birdY >= HEIGHT || birdY <= 0) {
            gameRunning = false;
            timer.stop();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            addPipe();
        }
    }

    private void addPipe() {
        int topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50) + 50);
        pipes.add(new Pipe(WIDTH, topHeight));
    }

    private boolean checkCollision(Pipe pipe) {
        return (birdX < pipe.getX() + PIPE_WIDTH && birdX + BIRD_WIDTH > pipe.getX() &&
                (birdY < pipe.getTopHeight() || birdY + BIRD_HEIGHT > pipe.getTopHeight() + PIPE_GAP));
    }

    private void restartGame() {
        pipes.clear();
        initGame();
        repaint();
    }

    private void runTests() {
        // Simple test cases to verify game mechanics
        assert !gameRunning : "Game should not be running before starting";
        startGame();
        assert gameRunning : "Game should be running after starting";

        // Simulate bird flap
        velocityY = FLAP_STRENGTH;
        updateGame();
        assert velocityY != FLAP_STRENGTH : "Velocity should change after flapping";

        // Simulate pipe movement
        Pipe testPipe = new Pipe(WIDTH, 200);
        pipes.add(testPipe);
        updateGame();
        assert testPipe.getX() < WIDTH : "Pipe should move to the left";

        // Simulate collision detection
        birdX = testPipe.getX() + PIPE_WIDTH / 2;
        birdY = testPipe.getTopHeight() + PIPE_GAP / 2;
        assert checkCollision(testPipe) : "Collision detection failed";

        System.out.println("All tests passed.");
    }

    public void startGame() {
        initGame();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                velocityY = FLAP_STRENGTH;
            }
            if (e.getKeyCode() == KeyEvent.VK_R && !gameRunning) {
                restartGame();
            }
        }
    }

    private static class Pipe {
        private int x;
        private final int topHeight;
        private final int bottomHeight;

        public Pipe(int x, int topHeight) {
            this.x = x;
            this.topHeight = topHeight;
            this.bottomHeight = HEIGHT - topHeight - PIPE_GAP;
        }

        public int getX() {
            return x;
        }

        public int getTopHeight() {
            return topHeight;
        }

        public int getBottomHeight() {
            return bottomHeight;
        }

        public void move() {
            x -= 5;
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

        game.runTests(); // Run tests after setup
    }
}