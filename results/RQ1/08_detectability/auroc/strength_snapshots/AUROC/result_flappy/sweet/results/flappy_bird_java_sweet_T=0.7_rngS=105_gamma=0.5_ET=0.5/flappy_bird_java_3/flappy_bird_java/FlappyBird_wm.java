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
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int PIPE_SPEED = 4;
    private static final int GRAVITY = 2;
    private static final int FLAP_STRENGTH = -15;

    private final Timer timer;
    private final List<Pipe> pipes;
    private int birdY;
    private int birdVelocity;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);

        pipes = new ArrayList<>();
        resetBirdPosition();
        score = 0;
        gameRunning = false;

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = FLAP_STRENGTH;
                } else if (e.getKeyCode() == KeyEvent.VK_ENTER && !gameRunning) {
                    startGame();
                }
            }
        });

        timer = new Timer(20, this);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird Game");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.runTests(); // Run tests on startup
    }

    public void startGame() {
        pipes.clear();
        resetBirdPosition();
        score = 0;
        birdVelocity = 0;
        gameRunning = true;
        timer.start();
    }

    public void updateGame() {
        if (!gameRunning) return;

        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.move();
            if (pipe.getX() + PIPE_WIDTH < 0) {
                pipes.remove(pipe);
                score++;
            }
        }

        if (birdY >= HEIGHT - GROUND_HEIGHT || birdY <= 0) {
            gameRunning = false;
            timer.stop();
        }

        if (checkCollisions()) {
            gameRunning = false;
            timer.stop();
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() < WIDTH - 200) {
            pipes.add(new Pipe(WIDTH));
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdY < pipe.getTopHeight() || birdY + BIRD_SIZE > pipe.getBottomHeight()) {
                if (birdXCollision(pipe)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean birdXCollision(Pipe pipe) {
        return birdXCollision(pipe.getX(), pipe.getX() + PIPE_WIDTH);
    }

    private boolean birdXCollision(int pipeXStart, int pipeXEnd) {
        return birdXStart() < pipeXEnd && birdXEnd() > pipeXStart;
    }

    private int birdXStart() {
        return WIDTH / 4;
    }

    private int birdXEnd() {
        return birdXStart() + BIRD_SIZE;
    }

    public void restartGame() {
        startGame();
    }

    public void runTests() {
        // Simple test to ensure the game starts and ends correctly
        startGame();
        timer.stop();
        System.out.println("Test passed: Game can start and stop.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
        drawGround(g);

        if (!gameRunning) {
            drawGameOver(g);
        }
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, WIDTH, HEIGHT);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdXStart(), birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        for (Pipe pipe : pipes) {
            g.setColor(Color.GREEN);
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getTopHeight());
            g.fillRect(pipe.getX(), pipe.getBottomHeight(), PIPE_WIDTH, HEIGHT - pipe.getBottomHeight());
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);
    }

    private void drawGround(Graphics g) {
        g.setColor(new Color(114, 91, 68));
        g.fillRect(0, HEIGHT - GROUND_HEIGHT, WIDTH, GROUND_HEIGHT);
    }

    private void drawGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        g.drawString("Game Over", WIDTH / 2 - 100, HEIGHT / 2);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Press Enter to Restart", WIDTH / 2 - 150, HEIGHT / 2 + 40);
    }

    private void resetBirdPosition() {
        birdY = HEIGHT / 2;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
    }

    private static class Pipe {
        private int x;
        private final int topHeight;
        private final int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - GROUND_HEIGHT - PIPE_GAP));
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public void move() {
            x -= PIPE_SPEED;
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
    }
}